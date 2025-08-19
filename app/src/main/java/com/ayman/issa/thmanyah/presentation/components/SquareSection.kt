package com.ayman.issa.thmanyah.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.ContentItem

@Composable
fun SquareSection(
    section: Section,
    isBigSquare: Boolean
) {
    val modifier = getSquareModifier(isBigSquare)

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SectionHeader(title = section.name)
        SquareItemsList(
            contentItems = section.contentItems,
            modifier = modifier
        )
    }
}

@Composable
private fun SquareItemsList(
    contentItems: List<ContentItem>,
    modifier: Modifier
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 4.dp),
        modifier = Modifier.height(220.dp)
    ) {
        items(contentItems) { contentItem ->
            SquareItem(
                contentItem = contentItem,
                modifier = modifier,
            )
        }
    }
}

private fun getSquareModifier(isBigSquare: Boolean): Modifier {
    return if (isBigSquare) {
        Modifier.size(320.dp)
    } else {
        Modifier.size(200.dp)
    }
}
