package com.vicoel.estoquecomida

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.vicoel.estoquecomida.ui.navigation.AppNavigation
import com.vicoel.estoquecomida.ui.theme.EstoqueTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EstoqueTheme {
    }
}