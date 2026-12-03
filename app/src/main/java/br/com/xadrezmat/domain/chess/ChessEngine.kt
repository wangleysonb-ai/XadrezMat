package br.com.xadrezmat.domain.chess

import kotlin.math.abs

enum class Side { WHITE, BLACK; fun other() = if (this == WHITE) BLACK else WHITE }
enum class Kind { KING, QUEEN, ROOK, BISHOP, KNIGHT, PAWN }
data class Piece(val side: Side, val kind: Kind)
data class Square(val row: Int, val col: Int) {
    fun valid() = row in 0..7 && col in 0..7
    fun notation() = "${'a' + col}${8 - row}"
}
data class Move(val from: Square, val to: Square, val promotion: Kind? = null)
data class GameState(
    val board: Map<Square, Piece>, val turn: Side = Side.WHITE,
    val castling: Set<String> = setOf("K", "Q", "k", "q"),
    val enPassant: Square? = null, val lastMove: Move? = null,
    val halfmoveClock: Int = 0, val fullmove: Int = 1
)
enum class GameResult { ONGOING, CHECK, CHECKMATE, STALEMATE, FIFTY_MOVE }
enum class Difficulty { EASY, MEDIUM, HARD }

object ChessEngine {
    fun initial(): GameState {
        val b = mutableMapOf<Square, Piece>()
        val order = listOf(Kind.ROOK, Kind.KNIGHT, Kind.BISHOP, Kind.QUEEN, Kind.KING, Kind.BISHOP, Kind.KNIGHT, Kind.ROOK)
        for (c in 0..7) {
            b[Square(0,c)] = Piece(Side.BLACK,order[c]); b[Square(1,c)] = Piece(Side.BLACK,Kind.PAWN)
            b[Square(6,c)] = Piece(Side.WHITE,Kind.PAWN); b[Square(7,c)] = Piece(Side.WHITE,order[c])
        }
        return GameState(b)
    }

    // ========== MOTOR EXISTENTE (seu código original) ==========
    private fun ray(s: GameState, from: Square, side: Side, directions: List<Pair<Int,Int>>, attacksOnly: Boolean = false): List<Square> {
        val out = mutableListOf<Square>()
        for ((dr,dc) in directions) {
            var p = Square(from.row+dr,from.col+dc)
            while (p.valid()) {
                val target = s.board[p]
                if (target == null) out.add(p)
                else { if (target.side != side && (attacksOnly || target.kind != Kind.KING)) out.add(p); break }
                p = Square(p.row+dr,p.col+dc)
            }
        }
        return out
    }
    private val straight = listOf(1 to 0,-1 to 0,0 to 1,0 to -1)
    private val diagonal = listOf(1 to 1,1 to -1,-1 to 1,-1 to -1)
    private fun destinations(s: GameState, from: Square, attacksOnly: Boolean = false): List<Square> {
        val piece = s.board[from] ?: return emptyList()
        val (side,kind) = piece
        fun addIfAvailable(r:Int,c:Int): Square? {
            val p=Square(r,c); if (!p.valid()) return null
            val other=s.board[p]
            return if (attacksOnly || other == null || (other.side != side && other.kind != Kind.KING)) p else null
        }
        return when(kind) {
            Kind.ROOK -> ray(s,from,side,straight,attacksOnly)
            Kind.BISHOP -> ray(s,from,side,diagonal,attacksOnly)
            Kind.QUEEN -> ray(s,from,side,straight+diagonal,attacksOnly)
            Kind.KNIGHT -> listOf(1 to 2,2 to 1,-1 to 2,-2 to 1,1 to -2,2 to -1,-1 to -2,-2 to -1).mapNotNull { (r,c)->addIfAvailable(from.row+r,from.col+c) }
            Kind.KING -> (straight+diagonal).mapNotNull { (r,c)->addIfAvailable(from.row+r,from.col+c) }
            Kind.PAWN -> {
                val dir=if(side==Side.WHITE) -1 else 1
                val result=mutableListOf<Square>()
                for(dc in listOf(-1,1)) {
                    val p=Square(from.row+dir,from.col+dc)
                    if(p.valid() && (attacksOnly || (s.board[p]?.let { it.side!=side && it.kind!=Kind.KING } == true) || (p==s.enPassant && s.board[Square(from.row,p.col)] == Piece(side.other(),Kind.PAWN)))) result.add(p)
                }
                if(!attacksOnly) {
                    val one=Square(from.row+dir,from.col)
                    if(one.valid() && s.board[one]==null) {
                        result.add(one)
                        val two=Square(from.row+2*dir,from.col)
                        if(from.row==(if(side==Side.WHITE)6 else 1) && s.board[two]==null) result.add(two)
                    }
                }
                result
            }
        }
    }
    fun attacked(s:GameState, square:Square, by:Side):Boolean = s.board.any { (from,p) -> p.side==by && square in destinations(s,from,true) }
    fun inCheck(s:GameState, side:Side):Boolean {
        val king=s.board.entries.firstOrNull { it.value==Piece(side,Kind.KING) }?.key ?: return true
        return attacked(s,king,side.other())
    }
    private fun castleAllowed(s:GameState, from:Square, to:Square, side:Side):Boolean {
        val row=if(side==Side.WHITE)7 else 0
        if(from!=Square(row,4) || to.row!=row || inCheck(s,side)) return false
        val short=to.col==6
        if(!short && to.col!=2) return false
        val right=if(side==Side.WHITE) (if(short)"K" else "Q") else (if(short)"k" else "q")
        if(right !in s.castling) return false
        val rookCol=if(short)7 else 0
        if(s.board[Square(row,rookCol)]!=Piece(side,Kind.ROOK)) return false
        val empty=if(short) listOf(5,6) else listOf(1,2,3)
        if(empty.any { s.board[Square(row,it)]!=null }) return false
        val traversed=if(short) listOf(5,6) else listOf(3,2)
        return traversed.none { attacked(s,Square(row,it),side.other()) }
    }
    fun legalMoves(s:GameState, from:Square):List<Move> {
        val piece=s.board[from] ?: return emptyList()
        if(piece.side!=s.turn) return emptyList()
        val dest=destinations(s,from).toMutableList()
        if(piece.kind==Kind.KING) {
            val row=if(piece.side==Side.WHITE)7 else 0
            for(col in listOf(2,6)) if(castleAllowed(s,from,Square(row,col),piece.side)) dest.add(Square(row,col))
        }
        return dest.flatMap { to ->
            val promotions=if(piece.kind==Kind.PAWN && to.row in listOf(0,7)) listOf(Kind.QUEEN,Kind.ROOK,Kind.BISHOP,Kind.KNIGHT) else listOf(null)
            promotions.map { Move(from,to,it) }
        }.filter { !inCheck(applyUnchecked(s,it),piece.side) }
    }
    fun allLegalMoves(s:GameState):List<Move> = s.board.keys.flatMap { legalMoves(s,it) }
    fun play(s:GameState, move:Move):GameState? {
        val valid=legalMoves(s,move.from)
        val selected=valid.firstOrNull { it==move } ?: if(move.promotion==null) valid.firstOrNull { it.from==move.from && it.to==move.to && it.promotion==Kind.QUEEN } else null
        return selected?.let { applyUnchecked(s,it) }
    }
    private fun applyUnchecked(s:GameState, move:Move):GameState {
        val b=s.board.toMutableMap()
        val piece=b.remove(move.from)!!
        val capture=b[move.to]!=null
        if(piece.kind==Kind.PAWN && move.to==s.enPassant && move.from.col!=move.to.col && b[move.to]==null) b.remove(Square(move.from.row,move.to.col))
        b[move.to]=if(move.promotion!=null) piece.copy(kind=move.promotion) else piece
        if(piece.kind==Kind.KING && abs(move.to.col-move.from.col)==2) {
            val row=move.from.row
            val short=move.to.col==6
            val rookFrom=Square(row,if(short)7 else 0)
            val rookTo=Square(row,if(short)5 else 3)
            b.remove(rookFrom)?.let { b[rookTo]=it }
        }
        val rights=s.castling.toMutableSet()
        if(piece.kind==Kind.KING) rights.removeAll(if(piece.side==Side.WHITE) listOf("K","Q") else listOf("k","q"))
        for((sq,right) in listOf(Square(7,0) to "Q",Square(7,7) to "K",Square(0,0) to "q",Square(0,7) to "k")) {
            if(move.from==sq || move.to==sq) rights.remove(right)
        }
        val ep=if(piece.kind==Kind.PAWN && abs(move.from.row-move.to.row)==2) Square((move.from.row+move.to.row)/2,move.from.col) else null
        return s.copy(board=b,turn=s.turn.other(),castling=rights,enPassant=ep,lastMove=move,
            halfmoveClock=if(piece.kind==Kind.PAWN || capture || (piece.kind==Kind.PAWN && move.to==s.enPassant))0 else s.halfmoveClock+1,
            fullmove=s.fullmove+(if(s.turn==Side.BLACK)1 else 0))
    }
    fun result(s:GameState):GameResult {
        val moves=allLegalMoves(s)
        if(moves.isEmpty()) return if(inCheck(s,s.turn)) GameResult.CHECKMATE else GameResult.STALEMATE
        if(s.halfmoveClock>=100) return GameResult.FIFTY_MOVE
        return if(inCheck(s,s.turn)) GameResult.CHECK else GameResult.ONGOING
    }

    // ========== NOVO: MÁQUINA - JOGAR CONTRA A MÁQUINA ==========
    private val values = mapOf(Kind.PAWN to 100, Kind.KNIGHT to 320, Kind.BISHOP to 330, Kind.ROOK to 500, Kind.QUEEN to 900, Kind.KING to 20000)

    private fun evaluate(s: GameState): Int {
        var score = 0
        for ((_, piece) in s.board) {
            val v = values[piece.kind] ?: 0
            score += if (piece.side == Side.WHITE) v else -v
        }
        // bônus simples de mobilidade
        score += allLegalMoves(s.copy(turn = Side.WHITE)).size * 2
        score -= allLegalMoves(s.copy(turn = Side.BLACK)).size * 2
        return score
    }

    private fun minimax(s: GameState, depth: Int, alpha: Int, beta: Int, maximizing: Boolean): Int {
        val res = result(s)
        if (depth == 0 || res == GameResult.CHECKMATE || res == GameResult.STALEMATE) {
            return when(res) {
                GameResult.CHECKMATE -> if (s.turn == Side.WHITE) -999999 else 999999
                else -> evaluate(s)
            }
        }
        var a = alpha
        var b = beta
        val moves = allLegalMoves(s).shuffled() // pra variar um pouco
        if (maximizing) {
            var maxEval = Int.MIN_VALUE
            for (m in moves) {
                val next = applyUnchecked(s, m)
                val eval = minimax(next, depth - 1, a, b, false)
                maxEval = maxOf(maxEval, eval)
                a = maxOf(a, eval)
                if (b <= a) break
            }
            return maxEval
        } else {
            var minEval = Int.MAX_VALUE
            for (m in moves) {
                val next = applyUnchecked(s, m)
                val eval = minimax(next, depth - 1, a, b, true)
                minEval = minOf(minEval, eval)
                b = minOf(b, eval)
                if (b <= a) break
            }
            return minEval
        }
    }

    fun findBestMove(state: GameState, difficulty: Difficulty = Difficulty.MEDIUM): Move? {
        val moves = allLegalMoves(state)
        if (moves.isEmpty()) return null

        // FÁCIL: joga aleatório
        if (difficulty == Difficulty.EASY) {
            return moves.random()
        }

        val depth = when(difficulty) {
            Difficulty.EASY -> 1
            Difficulty.MEDIUM -> 2
            Difficulty.HARD -> 3
        }

        var bestMove: Move? = null
        var bestValue = if (state.turn == Side.WHITE) Int.MIN_VALUE else Int.MAX_VALUE

        // Ordena capturas primeiro (melhora poda)
        val ordered = moves.sortedByDescending { state.board[it.to] != null }

        for (m in ordered) {
            val next = applyUnchecked(state, m)
            val value = minimax(next, depth - 1, Int.MIN_VALUE, Int.MAX_VALUE, state.turn == Side.BLACK)

            if (state.turn == Side.WHITE) {
                if (value > bestValue) { bestValue = value; bestMove = m }
            } else {
                if (value < bestValue) { bestValue = value; bestMove = m }
            }
        }
        return bestMove ?: moves.random()
    }
}