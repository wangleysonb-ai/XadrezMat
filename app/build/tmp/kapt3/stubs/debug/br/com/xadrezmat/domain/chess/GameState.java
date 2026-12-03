package br.com.xadrezmat.domain.chess;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\t\u0010%\u001a\u00020\u000fH\u00c6\u0003J\t\u0010&\u001a\u00020\u000fH\u00c6\u0003Je\u0010\'\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020\u000fH\u00d6\u0001J\t\u0010,\u001a\u00020\nH\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e\u00a8\u0006-"}, d2 = {"Lbr/com/xadrezmat/domain/chess/GameState;", "", "board", "", "Lbr/com/xadrezmat/domain/chess/Square;", "Lbr/com/xadrezmat/domain/chess/Piece;", "turn", "Lbr/com/xadrezmat/domain/chess/Side;", "castling", "", "", "enPassant", "lastMove", "Lbr/com/xadrezmat/domain/chess/Move;", "halfmoveClock", "", "fullmove", "<init>", "(Ljava/util/Map;Lbr/com/xadrezmat/domain/chess/Side;Ljava/util/Set;Lbr/com/xadrezmat/domain/chess/Square;Lbr/com/xadrezmat/domain/chess/Move;II)V", "getBoard", "()Ljava/util/Map;", "getTurn", "()Lbr/com/xadrezmat/domain/chess/Side;", "getCastling", "()Ljava/util/Set;", "getEnPassant", "()Lbr/com/xadrezmat/domain/chess/Square;", "getLastMove", "()Lbr/com/xadrezmat/domain/chess/Move;", "getHalfmoveClock", "()I", "getFullmove", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class GameState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<br.com.xadrezmat.domain.chess.Square, br.com.xadrezmat.domain.chess.Piece> board = null;
    @org.jetbrains.annotations.NotNull()
    private final br.com.xadrezmat.domain.chess.Side turn = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<java.lang.String> castling = null;
    @org.jetbrains.annotations.Nullable()
    private final br.com.xadrezmat.domain.chess.Square enPassant = null;
    @org.jetbrains.annotations.Nullable()
    private final br.com.xadrezmat.domain.chess.Move lastMove = null;
    private final int halfmoveClock = 0;
    private final int fullmove = 0;
    
    public GameState(@org.jetbrains.annotations.NotNull()
    java.util.Map<br.com.xadrezmat.domain.chess.Square, br.com.xadrezmat.domain.chess.Piece> board, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.Side turn, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> castling, @org.jetbrains.annotations.Nullable()
    br.com.xadrezmat.domain.chess.Square enPassant, @org.jetbrains.annotations.Nullable()
    br.com.xadrezmat.domain.chess.Move lastMove, int halfmoveClock, int fullmove) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<br.com.xadrezmat.domain.chess.Square, br.com.xadrezmat.domain.chess.Piece> getBoard() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.domain.chess.Side getTurn() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> getCastling() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final br.com.xadrezmat.domain.chess.Square getEnPassant() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final br.com.xadrezmat.domain.chess.Move getLastMove() {
        return null;
    }
    
    public final int getHalfmoveClock() {
        return 0;
    }
    
    public final int getFullmove() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<br.com.xadrezmat.domain.chess.Square, br.com.xadrezmat.domain.chess.Piece> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.domain.chess.Side component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final br.com.xadrezmat.domain.chess.Square component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final br.com.xadrezmat.domain.chess.Move component5() {
        return null;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.domain.chess.GameState copy(@org.jetbrains.annotations.NotNull()
    java.util.Map<br.com.xadrezmat.domain.chess.Square, br.com.xadrezmat.domain.chess.Piece> board, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.domain.chess.Side turn, @org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> castling, @org.jetbrains.annotations.Nullable()
    br.com.xadrezmat.domain.chess.Square enPassant, @org.jetbrains.annotations.Nullable()
    br.com.xadrezmat.domain.chess.Move lastMove, int halfmoveClock, int fullmove) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}