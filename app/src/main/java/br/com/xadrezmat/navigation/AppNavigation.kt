package br.com.xadrezmat.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.xadrezmat.feature.reports.ReportsScreen
import br.com.xadrezmat.feature.sync.SyncScreen
import br.com.xadrezmat.feature.chess.ChessScreen
import br.com.xadrezmat.feature.math.MathScreen
import br.com.xadrezmat.feature.school.SchoolRoot
import br.com.xadrezmat.feature.school.SchoolViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val schoolViewModel: SchoolViewModel = hiltViewModel()
    NavHost(navController = navController, startDestination = "school") {
        composable("school") { SchoolRoot(schoolViewModel, onModule = { navController.navigate(it) }) }
        composable("chess") { ChessScreen(onBack = { navController.popBackStack() }) }
        composable("math") { MathScreen(onBack = { navController.popBackStack() }, school = schoolViewModel) }
        composable("sync") { SyncScreen(onBack = { navController.popBackStack() }) }
        composable("reports") { ReportsScreen(onBack = { navController.popBackStack() }) }
    }
}
