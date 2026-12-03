package br.com.xadrezmat

import br.com.xadrezmat.core.ui.theme.XadrezMatTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import br.com.xadrezmat.navigation.AppNavigation
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            XadrezMatTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var mostrarAbertura by rememberSaveable {
                        mutableStateOf(true)
                    }

                    if (mostrarAbertura) {
                        TelaAberturaXadrezMat(
                            aoContinuar = {
                                mostrarAbertura = false
                            }
                        )
                    } else {
                        AppNavigation()
                    }
                }
            }
        }
    }
}



@Composable
fun TelaAberturaXadrezMat(
    aoContinuar: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF145C8C))
    ) {
        Image(
            painter = painterResource(
                id = R.drawable.fundo_xadrezmat
            ),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Button(
            onClick = aoContinuar,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
        ) {
            Text("Entrar no XadrezMat")
        }
    }
}


