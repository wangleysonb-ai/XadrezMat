package br.com.xadrezmat.domain.chess;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2 = {"Lbr/com/xadrezmat/domain/chess/GameResult;", "", "<init>", "(Ljava/lang/String;I)V", "ONGOING", "CHECK", "CHECKMATE", "STALEMATE", "FIFTY_MOVE", "app_debug"})
public enum GameResult {
    /*public static final*/ ONGOING /* = new ONGOING() */,
    /*public static final*/ CHECK /* = new CHECK() */,
    /*public static final*/ CHECKMATE /* = new CHECKMATE() */,
    /*public static final*/ STALEMATE /* = new STALEMATE() */,
    /*public static final*/ FIFTY_MOVE /* = new FIFTY_MOVE() */;
    
    GameResult() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<br.com.xadrezmat.domain.chess.GameResult> getEntries() {
        return null;
    }
}