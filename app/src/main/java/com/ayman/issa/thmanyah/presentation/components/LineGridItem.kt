package com.ayman.issa.thmanyah.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.MoreVert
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ayman.issa.thmanyah.R
import com.ayman.issa.thmanyah.domain.model.ContentItem
import com.ayman.issa.thmanyah.ui.theme.*

@Composable
fun LineGridItem(
    contentItem: ContentItem,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth(0.95f)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ContentImage(contentItem = contentItem)
            ContentDetails(contentItem = contentItem)
        }
    }
}

@Composable
private fun ContentImage(
    contentItem: ContentItem
) {
    Box(
        modifier = Modifier
            .size(120.dp),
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
        PlayButton()
    }
}

@Composable
private fun PlayButton() {
    Box(
        modifier = Modifier
            .size(48.dp)
            .background(
                color = Color.White.copy(alpha = 0.95f),
                shape = RoundedCornerShape(24.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = stringResource(R.string.content_play_button_description),
            tint = DarkBackground,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
private fun ContentDetails(
    contentItem: ContentItem
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PublishedTime(publishedAt = contentItem.publishedAt)
        ContentTitle(title = contentItem.title)
        ContentActions(contentItem = contentItem)
    }
}

@Composable
private fun PublishedTime(
    publishedAt: String?
) {
    publishedAt?.let { time ->
        Text(
            text = time,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.6f),
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun ContentTitle(
    title: String
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        minLines = 2,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        color = Color.White
    )
}

@Composable
private fun ContentActions(
    contentItem: ContentItem
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        DurationInfo(duration = contentItem.duration)
        ActionButtons()
    }
}

@Composable
private fun DurationInfo(
    duration: String?
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        duration?.let { dur ->
            Text(
                text = dur,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun ActionButtons() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PlayActionButton()
        MoreOptionsButton()
        AddToQueueButton()
    }
}

@Composable
private fun PlayActionButton() {
    IconButton(
        onClick = { },
        modifier = Modifier.size(32.dp)
    ) {
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = stringResource(R.string.content_play_button_description),
            tint = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.size(16.dp)
        )
    }
}

@Composable
private fun MoreOptionsButton() {
    IconButton(
        onClick = { },
        modifier = Modifier.size(32.dp)
    ) {
        Icon(
            imageVector = Icons.Default.MoreVert,
            contentDescription = stringResource(R.string.content_more_options_description),
            tint = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.size(16.dp)
        )
    }
}

@Composable
private fun AddToQueueButton() {
    IconButton(
        onClick = { },
        modifier = Modifier.size(32.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.List,
            contentDescription = stringResource(R.string.content_add_to_queue_description),
            tint = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.size(16.dp)
        )
    }
}
