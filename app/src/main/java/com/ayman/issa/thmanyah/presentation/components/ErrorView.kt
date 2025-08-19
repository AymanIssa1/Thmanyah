package com.ayman.issa.thmanyah.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.ui.theme.DarkBackground

@Composable
fun ErrorView(
    error: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground),
        contentAlignment = Alignment.Center
    ) {
        ErrorContent(
            error = error,
            onRetry = onRetry
        )
    }
}

@Composable
private fun ErrorContent(
    error: String,
    onRetry: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(32.dp)
    ) {
        ErrorIcon()
        ErrorTitle()
        ErrorMessage(error = error)
        RetryButton(onRetry = onRetry)
    }
}

@Composable
private fun ErrorIcon() {
    Icon(
        imageVector = Icons.Default.Info,
        contentDescription = stringResource(R.string.error_icon_description),
        modifier = Modifier.size(64.dp),
        tint = Color(0xFFFF9800)
    )
}

@Composable
private fun ErrorTitle() {
    Text(
        text = stringResource(R.string.error_something_went_wrong),
        style = MaterialTheme.typography.headlineSmall,
        textAlign = TextAlign.Center,
        color = Color.White
    )
}

@Composable
private fun ErrorMessage(
    error: String
) {
    Text(
        text = error,
        style = MaterialTheme.typography.bodyMedium,
        color = Color.Gray,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun RetryButton(
    onRetry: () -> Unit
) {
    Button(
        onClick = onRetry,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(stringResource(R.string.error_try_again))
    }
}

