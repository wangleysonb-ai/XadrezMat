package br.com.xadrezmat.feature.school;

import androidx.compose.foundation.layout.*;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import br.com.xadrezmat.R;

@kotlin.Metadata(mv = {2, 1, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a0\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000bH\u0003\u001a4\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a\u0010\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003\u001a\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\tH\u0003\u001a\u0010\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003\u001aP\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0003\u00a8\u0006\u001a"}, d2 = {"SchoolRoot", "", "vm", "Lbr/com/xadrezmat/feature/school/SchoolViewModel;", "onModule", "Lkotlin/Function1;", "", "CredentialsScreen", "setup", "", "onSubmit", "Lkotlin/Function3;", "SchoolDashboard", "name", "role", "TeachersScreen", "ClassesScreen", "admin", "StudentsScreen", "ChoiceField", "label", "selected", "choices", "", "onSelect", "display", "app_debug"})
public final class SchoolScreensKt {
    
    @androidx.compose.runtime.Composable()
    public static final void SchoolRoot(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.feature.school.SchoolViewModel vm, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onModule) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CredentialsScreen(boolean setup, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> onSubmit) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SchoolDashboard(br.com.xadrezmat.feature.school.SchoolViewModel vm, java.lang.String name, java.lang.String role, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onModule) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TeachersScreen(br.com.xadrezmat.feature.school.SchoolViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ClassesScreen(br.com.xadrezmat.feature.school.SchoolViewModel vm, boolean admin) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StudentsScreen(br.com.xadrezmat.feature.school.SchoolViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ChoiceField(java.lang.String label, java.lang.String selected, java.util.List<java.lang.String> choices, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSelect, kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.String> display) {
    }
}