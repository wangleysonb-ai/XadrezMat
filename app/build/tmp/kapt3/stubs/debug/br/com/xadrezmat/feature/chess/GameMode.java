package br.com.xadrezmat.feature.chess;

import androidx.compose.foundation.layout.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import br.com.xadrezmat.R;
import br.com.xadrezmat.domain.chess.*;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lbr/com/xadrezmat/feature/chess/GameMode;", "", "<init>", "(Ljava/lang/String;I)V", "HUMAN_VS_HUMAN", "HUMAN_VS_AI", "app_debug"})
public enum GameMode {
    /*public static final*/ HUMAN_VS_HUMAN /* = new HUMAN_VS_HUMAN() */,
    /*public static final*/ HUMAN_VS_AI /* = new HUMAN_VS_AI() */;
    
    GameMode() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<br.com.xadrezmat.feature.chess.GameMode> getEntries() {
        return null;
    }
}