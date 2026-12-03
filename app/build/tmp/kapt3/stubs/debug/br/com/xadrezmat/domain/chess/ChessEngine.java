package br.com.xadrezmat.domain.chess;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005JJ\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J\u001e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\fJ\u0016\u0010\u0018\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ(\u0010\u0019\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bJ\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00072\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001cJ\u0018\u0010 \u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\u000e\u0010!\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0005H\u0002J0\u0010\'\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u0011H\u0002J\u001a\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010-\u001a\u00020\u00052\b\b\u0002\u0010.\u001a\u00020/R \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f0$X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2 = {"Lbr/com/xadrezmat/domain/chess/ChessEngine;", "", "<init>", "()V", "initial", "Lbr/com/xadrezmat/domain/chess/GameState;", "ray", "", "Lbr/com/xadrezmat/domain/chess/Square;", "s", "from", "side", "Lbr/com/xadrezmat/domain/chess/Side;", "directions", "Lkotlin/Pair;", "", "attacksOnly", "", "straight", "diagonal", "destinations", "attacked", "square", "by", "inCheck", "castleAllowed", "to", "legalMoves", "Lbr/com/xadrezmat/domain/chess/Move;", "allLegalMoves", "play", "move", "applyUnchecked", "result", "Lbr/com/xadrezmat/domain/chess/GameResult;", "values", "", "Lbr/com/xadrezmat/domain/chess/Kind;", "evaluate", "minimax", "depth", "alpha", "beta", "maximizing", "findBestMove", "state", "difficulty", "Lbr/com/xadrezmat/domain/chess/Difficulty;", "app_debug"})
public final class ChessEngine {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> straight = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> diagonal = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<br.com.xadrezmat.domain.chess.Kind, java.lang.Integer> values = null;
    @org.jetbrains.annotations.NotNull()
    public static final br.com.xadrezmat.domain.chess.ChessEngine INSTANCE = null;
    
    private ChessEngine() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.domain.chess.GameState initial() {
        return null;
    }
    
    private final java.util.List<br.com.xadrezmat.domain.chess.Square> ray(br.com.xadrezmat.domain.chess.GameState s, br.com.xadrezmat.domain.chess.Square from, br.com.xadrezmat.domain.chess.Side side, java.util.List<kotlin.Pair<java.lang.Integer, java.lang.Integer>> directions, boolean attacksOnly) {
        return null;
    }
    
    private final java.util.List<br.com.xadrezmat.domain.chess.Square> destinations(br.com.xadrezmat.domain.chess.GameState s, br.com.xadrezmat.domain.chess.Square from, boolean attacksOnly) {
        return null;
    }
    
    public final boolean attacked(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.GameState s, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.Square square, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.Side by) {
        return false;
    }
    
    public final boolean inCheck(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.GameState s, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.Side side) {
        return false;
    }
    
    private final boolean castleAllowed(br.com.xadrezmat.domain.chess.GameState s, br.com.xadrezmat.domain.chess.Square from, br.com.xadrezmat.domain.chess.Square to, br.com.xadrezmat.domain.chess.Side side) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<br.com.xadrezmat.domain.chess.Move> legalMoves(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.GameState s, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.Square from) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<br.com.xadrezmat.domain.chess.Move> allLegalMoves(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.GameState s) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final br.com.xadrezmat.domain.chess.GameState play(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.GameState s, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.Move move) {
        return null;
    }
    
    private final br.com.xadrezmat.domain.chess.GameState applyUnchecked(br.com.xadrezmat.domain.chess.GameState s, br.com.xadrezmat.domain.chess.Move move) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.domain.chess.GameResult result(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.GameState s) {
        return null;
    }
    
    private final int evaluate(br.com.xadrezmat.domain.chess.GameState s) {
        return 0;
    }
    
    private final int minimax(br.com.xadrezmat.domain.chess.GameState s, int depth, int alpha, int beta, boolean maximizing) {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final br.com.xadrezmat.domain.chess.Move findBestMove(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.GameState state, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.Difficulty difficulty) {
        return null;
    }
}