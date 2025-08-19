package com.ayman.issa.thmanyah.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.ui.theme.*

@Composable
fun QueueCard(
    contentItem: ContentItem,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = DarkSurface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CardImage(contentItem = contentItem)
            CardTitle(title = contentItem.title)
        }
    }
}

@Composable
private fun CardImage(
    contentItem: ContentItem
) {
    Box(
        modifier = Modifier
            .size(100.dp),
        contentAlignment = Alignment.Center
    ) {
        contentItem.imageUrl?.let { imageUrl ->
            AsyncImage(
                model = imageUrl,
                contentDescription = contentItem.title,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
        }
        CardPlayButton()
    }
}

@Composable
private fun CardPlayButton() {
    Box(
        modifier = Modifier
            .size(36.dp)
            .background(
                color = Color.White.copy(alpha = 0.95f),
                shape = RoundedCornerShape(18.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = stringResource(R.string.content_play_button_description),
            tint = DarkBackground,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun CardTitle(
    title: String
) {
    Text(
        text = title,
        style = MaterialTheme.typography.bodySmall,
        fontWeight = FontWeight.SemiBold,
        minLines = 2,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        textAlign = TextAlign.Center
    )
}
