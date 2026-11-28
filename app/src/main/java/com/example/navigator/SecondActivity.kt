package com.example.navigator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.navigator.ui.components.CenteredActionScreen
import com.example.navigator.ui.theme.NavigatorTheme

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigatorTheme {
                SecondScreen(
                    onBackToMain = {
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
fun SecondScreen(onBackToMain: () -> Unit) {
    CenteredActionScreen(
        title = stringResource(R.string.second_activity_title),
        buttonLabel = stringResource(R.string.back_to_main_activity),
        onButtonClick = onBackToMain
    )
}

@Preview(showBackground = true)
@Composable
private fun SecondScreenPreview() {
    NavigatorTheme {
        SecondScreen(onBackToMain = {})
    }
}
