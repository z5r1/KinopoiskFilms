package ru.fdev.kinopoiskfilms.ui.screens.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.fdev.kinopoiskfilms.ui.screens.components.models.CustomSnackbarVisuals
import ru.fdev.kinopoiskfilms.ui.theme.KinopoiskFilmsTheme

@Composable
fun CustomSnackbarHost(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    SnackbarHost(
        hostState = hostState,
        snackbar = { data ->
            val visuals = data.visuals
            val title = if (visuals is CustomSnackbarVisuals) {
                visuals.title
            } else {
                null
            }

            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                title?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(2.dp))
                }
                Text(
                    text = data.visuals.message,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 14.sp
                )

                data.visuals.actionLabel?.let { actionLabel ->
                    Spacer(Modifier.height(8.dp))
                    Text(
                        modifier = Modifier.clickable(onClick = {
                            if (data.visuals.withDismissAction) data.dismiss() else data.performAction()
                        }),
                        text = actionLabel,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 14.sp
                    )
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewCustomSnackbarVisualsHost() {
    KinopoiskFilmsTheme {
        val hostState = remember { SnackbarHostState() }
        LaunchedEffect(Unit) {
            hostState.showSnackbar(
                CustomSnackbarVisuals(
                    title = "Title",
                    message = "PreviewCustomSnackbarHost",
                    actionLabel = "Action"
                )
            )
        }
        CustomSnackbarHost(
            hostState = hostState,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewCustomSnackbarHost() {
    KinopoiskFilmsTheme {
        val hostState = remember { SnackbarHostState() }
        LaunchedEffect(Unit) {
            hostState.showSnackbar(
                message = "PreviewCustomSnackbarHost",
                actionLabel = "Action"
            )
        }
        CustomSnackbarHost(
            hostState = hostState,
            modifier = Modifier.fillMaxWidth()
        )
    }
}