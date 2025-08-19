package com.ayman.issa.thmanyah.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.ContentItem

@Composable
fun TwoLinesGridSection(section: Section) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SectionHeader(title = section.name)
        TwoLinesGrid(
            contentItems = section.contentItems
        )
    }
}

@Composable
private fun TwoLinesGrid(
    contentItems: List<ContentItem>
) {
    LazyHorizontalGrid(
        rows = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = Modifier.height(320.dp)
    ) {
        items(contentItems) { contentItem ->
            LineGridItem(
                contentItem = contentItem,
                modifier = Modifier.width(300.dp).height(140.dp),
            )
        }
    }
}
