package com.ayman.issa.thmanyah.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ayman.issa.thmanyah.domain.model.ContentItem
import kotlin.random.Random

@Composable
fun SquareItem(
    contentItem: ContentItem,
    modifier: Modifier = Modifier
) {
    val backgroundColor = generateBackgroundColor(contentItem.id)
    
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        SquareItemContent(contentItem = contentItem)
    }
}

@Composable
private fun SquareItemContent(
    contentItem: ContentItem
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        SquareItemImage(imageUrl = contentItem.imageUrl)
        Spacer(modifier = Modifier.height(8.dp))
        SquareItemTitle(title = contentItem.title)
    }
}

@Composable
private fun SquareItemImage(
    imageUrl: String?
) {
    AsyncImage(
        model = imageUrl,
        contentDescription = null,
        modifier = Modifier.size(120.dp)
    )
}

@Composable
private fun SquareItemTitle(
    title: String
) {
    Text(
        text = title,
        color = Color.White,
        style = MaterialTheme.typography.titleMedium,
        textAlign = TextAlign.Center,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
    )
}

@Composable
private fun generateBackgroundColor(
    id: String
): Brush {
    val random = remember(id) { Random(id.hashCode()) }
    
    return remember(id) {
        val hue = random.nextFloat() * 360f
        val saturation = random.nextFloat() * 0.3f + 0.4f
        val lightness = random.nextFloat() * 0.2f + 0.3f
        
        val baseColor = Color.hsv(hue, saturation, lightness)
        val darkerColor = Color.hsv(hue, saturation, lightness * 0.7f)
        
        Brush.linearGradient(
            colors = listOf(baseColor, darkerColor),
        )
    }
}
