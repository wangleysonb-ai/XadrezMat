package br.com.xadrezmat.feature.reports;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import br.com.xadrezmat.R;
import java.nio.charset.StandardCharsets;

@kotlin.Metadata(mv = {2, 1, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002\u001a\u0016\u0010\t\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002\u001a \u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007\u001a\"\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0003\u001a\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0007H\u0003\u001a\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0007H\u0003\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u001a"}, d2 = {"AzulEscuro", "Landroidx/compose/ui/graphics/Color;", "J", "AzulTexto", "VerdeBotao", "Ciano", "csvCell", "", "value", "exportCsv", "rows", "", "Lbr/com/xadrezmat/feature/reports/ReportRow;", "ReportsScreen", "", "onBack", "Lkotlin/Function0;", "vm", "Lbr/com/xadrezmat/feature/reports/ReportsViewModel;", "ReportSummaryCard", "title", "modifier", "Landroidx/compose/ui/Modifier;", "ReportSectionTitle", "ReportInfoCard", "message", "app_debug"})
public final class ReportsScreenKt {
    private static final long AzulEscuro = 0L;
    private static final long AzulTexto = 0L;
    private static final long VerdeBotao = 0L;
    private static final long Ciano = 0L;
    
    private static final java.lang.String csvCell(java.lang.String value) {
        return null;
    }
    
    private static final java.lang.String exportCsv(java.util.List<br.com.xadrezmat.feature.reports.ReportRow> rows) {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void ReportsScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.feature.reports.ReportsViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ReportSummaryCard(java.lang.String title, java.lang.String value, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ReportSectionTitle(java.lang.String title) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ReportInfoCard(java.lang.String message) {
    }
}