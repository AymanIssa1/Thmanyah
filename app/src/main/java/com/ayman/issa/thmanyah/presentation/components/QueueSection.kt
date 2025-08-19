package com.ayman.issa.thmanyah.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.ContentItem

@Composable
fun QueueSection(section: Section) {
    val listState = rememberLazyListState()
    
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SectionHeader(title = section.name)
        QueueItemsList(
            contentItems = section.contentItems,
            listState = listState
        )
    }
}

@Composable
private fun QueueItemsList(
    contentItems: List<ContentItem>,
    listState: LazyListState
) {
    LazyRow(
        state = listState,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        items(contentItems) { contentItem ->
            QueueCard(
                contentItem = contentItem,
                modifier = Modifier.width(120.dp),
            )
        }
    }
}
