package br.com.xadrezmat.domain.chess

import org.junit.Assert.*
import org.junit.Test

class ChessEngineTest {
    @Test fun initialHasTwentyLegalMoves() { assertEquals(20, ChessEngine.allLegalMoves(ChessEngine.initial()).size) }
    @Test fun pawnMovesTwoSquares() {
        val s=ChessEngine.initial()
        assertNotNull(ChessEngine.play(s,Move(Square(6,4),Square(4,4))))
    }
    @Test fun foolMate() {
        var s=ChessEngine.initial()
        val moves=listOf("f2" to "f3","e7" to "e5","g2" to "g4","d8" to "h4")
        for((a,b) in moves) s=ChessEngine.play(s,Move(square(a),square(b)))!!
        assertEquals(GameResult.CHECKMATE,ChessEngine.result(s))
    }
    @Test fun cannotMoveOutOfTurn() { assertNull(ChessEngine.play(ChessEngine.initial(),Move(square("e7"),square("e5")))) }
    private fun square(t:String)=Square(8-t[1].digitToInt(),t[0]-'a')
}
