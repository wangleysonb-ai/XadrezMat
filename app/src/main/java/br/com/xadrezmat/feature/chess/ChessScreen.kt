package br.com.xadrezmat.feature.chess

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.xadrezmat.R
import br.com.xadrezmat.domain.chess.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

private fun symbol(p: Piece): String = when (p.kind) {
    Kind.KING -> "♔"; Kind.QUEEN -> "♕"; Kind.ROOK -> "♖"
    Kind.BISHOP -> "♗"; Kind.KNIGHT -> "♘"; Kind.PAWN -> "♙"
}
private fun sideName(side: Side) = if (side == Side.WHITE) "Brancas" else "Pretas"
enum class GameMode { HUMAN_VS_HUMAN, HUMAN_VS_AI }

@Composable
private fun PieceViewFlat(piece: Piece) {
    // ESTILO DA SUA FOTO: PLANO, SEM BOLINHA
    if (piece.side == Side.WHITE) {
        // Branca = branca com contorno preto fino igual da foto
        Box(contentAlignment = Alignment.Center) {
            Text(text = symbol(piece), fontSize = 32.sp, color = Color.Black, fontWeight = FontWeight.Bold, modifier = Modifier.offset(x = 0.8.dp, y = 0.8.dp))
            Text(text = symbol(piece), fontSize = 32.sp, color = Color.Black, fontWeight = FontWeight.Bold, modifier = Modifier.offset(x = (-0.8).dp, y = (-0.8).dp))
            Text(text = symbol(piece), fontSize = 32.sp, color = Color.White, fontWeight = FontWeight.Bold, style = TextStyle(shadow = Shadow(Color.Black, Offset(0f,0f), 0.8f)))
        }
    } else {
        // Preta = toda preta sólida igual da foto
        Text(text = symbol(piece), fontSize = 30.sp, color = Color.Black, fontWeight = FontWeight.Black)
    }
}

@Composable
fun ChessScreen(onBack: () -> Unit) {
    var state by remember { mutableStateOf(ChessEngine.initial()) }
    var selected by remember { mutableStateOf<Square?>(null) }
    var history by remember { mutableStateOf(listOf<GameState>()) }
    var promotion by remember { mutableStateOf<Pair<Square, Square>?>(null) }
    var gameMode by remember { mutableStateOf(GameMode.HUMAN_VS_AI) }
    var difficulty by remember { mutableStateOf(Difficulty.MEDIUM) }
    var isAiThinking by remember { mutableStateOf(false) }

    val result = remember(state) { ChessEngine.result(state) }
    val choices = remember(state, selected) { selected?.let { ChessEngine.legalMoves(state, it) } ?: emptyList() }

    fun move(from: Square, to: Square, promote: Kind? = null) {
        val next = ChessEngine.play(state, Move(from, to, promote))
        if (next != null) { history = history + state; state = next; selected = null }
    }

    LaunchedEffect(state, gameMode, difficulty) {
        if (gameMode == GameMode.HUMAN_VS_AI && state.turn == Side.BLACK && (result == GameResult.ONGOING || result == GameResult.CHECK)) {
            isAiThinking = true; delay(500)
            val best = withContext(Dispatchers.Default) { ChessEngine.findBestMove(state, difficulty) }
            best?.let { b -> ChessEngine.play(state, b)?.let { n -> history = history + state; state = n } }
            isAiThinking = false
        }
    }

    // CORES IGUAL SUA FOTO: MARROM
    val lightSquare = Color(0xFFFFCE9E) // bege claro da foto
    val darkSquare = Color(0xFFD18B47)  // marrom da foto
    val selectedColor = Color(0xFFF6F669)
    val lastMoveColor = Color(0xFFF0C040)
    val checkColor = Color(0xFFE94E4E)

    Box(Modifier.fillMaxSize()) {
        Image(painter = painterResource(R.drawable.fundo_xadrez_interativo), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        Column(Modifier.fillMaxSize().padding(12.dp)) {
            Surface(color = Color(0xFF102A56).copy(0.92f), shape = RoundedCornerShape(16.dp)) {
                Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(onClick = onBack) { Text("←") }
                    Spacer(Modifier.width(10.dp))
                    Text("XadrezMat", color = Color.White, fontWeight = FontWeight.Black, fontSize = 18.sp)
                    Spacer(Modifier.weight(1f))
                    if (isAiThinking) CircularProgressIndicator(Modifier.size(18.dp), color = Color.White, strokeWidth = 2.dp)
                }
            }
            Spacer(Modifier.height(10.dp))
            Card(colors = CardDefaults.cardColors(Color.White), shape = RoundedCornerShape(12.dp)) {
                Column(Modifier.padding(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(selected = gameMode==GameMode.HUMAN_VS_HUMAN, onClick = { gameMode=GameMode.HUMAN_VS_HUMAN; state=ChessEngine.initial(); history=emptyList() }, label = { Text("👥 2 Jog", fontSize = 12.sp) }, modifier = Modifier.weight(1f))
                        FilterChip(selected = gameMode==GameMode.HUMAN_VS_AI, onClick = { gameMode=GameMode.HUMAN_VS_AI; state=ChessEngine.initial(); history=emptyList() }, label = { Text("🤖 Máquina", fontSize = 12.sp) }, modifier = Modifier.weight(1f))
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Surface(color = Color(0xFF102A56), shape = RoundedCornerShape(10.dp)) {
                Text(when { isAiThinking -> "🤖 Pensando..."; result==GameResult.CHECKMATE -> "Xeque-mate!"; result==GameResult.CHECK -> "Xeque!"; else -> "Vez: ${sideName(state.turn)}" }, Modifier.fillMaxWidth().padding(10.dp), color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(10.dp))

            // TABULEIRO MARROM ESTILO SUA FOTO
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Card(shape = RoundedCornerShape(4.dp), modifier = Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(4.dp)).border(6.dp, Color.Black, RoundedCornerShape(4.dp))) {
                    Column(Modifier.fillMaxWidth().background(Color.Black).padding(0.dp)) {
                        for (r in 0..7) {
                            Row(Modifier.fillMaxWidth()) {
                                for (c in 0..7) {
                                    val sq = Square(r, c)
                                    val piece = state.board[sq]
                                    val isSelected = sq == selected
                                    val isAvailable = choices.any { it.to == sq }
                                    val isLast = state.lastMove?.let { it.from==sq || it.to==sq } == true
                                    val isKingCheck = piece?.kind==Kind.KING && piece.side==state.turn && result==GameResult.CHECK
                                    val base = if ((r+c)%2==0) lightSquare else darkSquare
                                    val bg = when { isKingCheck -> checkColor; isSelected -> selectedColor; isLast -> lastMoveColor; else -> base }
                                    Box(modifier = Modifier.weight(1f).aspectRatio(1f).background(bg)
                                        .clickable(enabled = !isAiThinking) {
                                            if (result in listOf(GameResult.CHECKMATE, GameResult.STALEMATE, GameResult.FIFTY_MOVE)) return@clickable
                                            if (gameMode==GameMode.HUMAN_VS_AI && state.turn==Side.BLACK) return@clickable
                                            val origin = selected
                                            if (origin!=null && isAvailable) {
                                                val poss = choices.filter { it.to==sq }
                                                if (poss.any { it.promotion!=null }) promotion = origin to sq else move(origin, sq)
                                            } else { selected = if (state.board[sq]?.side==state.turn) sq else null }
                                        }, contentAlignment = Alignment.Center
                                    ) {
                                        if (isAvailable) {
                                            if (piece != null) Box(Modifier.fillMaxSize().border(3.dp, Color.Red))
                                            else Box(Modifier.size(14.dp).background(Color.Black.copy(0.35f), RoundedCornerShape(50)))
                                        }
                                        piece?.let { PieceViewFlat(it) }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            Card(colors = CardDefaults.cardColors(Color.White), shape = RoundedCornerShape(14.dp), elevation = CardDefaults.cardElevation(6.dp)) {
                Row(Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { state=ChessEngine.initial(); history=emptyList(); selected=null }, modifier = Modifier.weight(1f).height(48.dp), colors = ButtonDefaults.buttonColors(Color(0xFF102A56))) { Text("🔄 Nova", fontWeight = FontWeight.Bold) }
                    Button(onClick = { if(history.isNotEmpty()){ state=history.last(); history=history.dropLast(1)} }, modifier = Modifier.weight(1f).height(48.dp), enabled = history.isNotEmpty(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32), disabledContainerColor = Color.Gray)) { Text("↩️ Desfazer ${history.size}", fontSize = 13.sp, fontWeight = FontWeight.Bold) }
                }
            }
        }
        promotion?.let { (from, to) ->
            AlertDialog(onDismissRequest = { promotion=null }, title = { Text("Promover peão") },
                text = { Column { listOf(Kind.QUEEN to "Dama", Kind.ROOK to "Torre", Kind.BISHOP to "Bispo", Kind.KNIGHT to "Cavalo").forEach { (k,l) -> Button(onClick = { move(from,to,k); promotion=null }, modifier = Modifier.fillMaxWidth().padding(2.dp)) { Text(l) } } } },
                confirmButton = {})
        }
    }
}