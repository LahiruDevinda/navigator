package com.example.navigator

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.navigator.ui.components.CenteredActionScreen
import com.example.navigator.ui.theme.NavigatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigatorTheme {
                MainScreen(
                    onNavigateToSecond = {
                        val intent = Intent(this, SecondActivity::class.java)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun MainScreen(onNavigateToSecond: () -> Unit) {
    CenteredActionScreen(
        title = stringResource(R.string.app_name),
        buttonLabel = stringResource(R.string.go_to_second_activity),
        onButtonClick = onNavigateToSecond
    )
}

@Preview(showBackground = true)
@Composable
private fun MainScreenPreview() {
    NavigatorTheme {
        MainScreen(onNavigateToSecond = {})
    }
}
