package com.ayman.issa.thmanyah.presentation.components

import androidx.compose.runtime.Composable
import com.ayman.issa.thmanyah.domain.model.Section
import com.ayman.issa.thmanyah.domain.model.SectionType

@Composable
fun SectionFactory(section: Section) {
    when (section.type) {
        SectionType.TWO_LINES_GRID -> TwoLinesGridSection(section = section)
        SectionType.SQUARE -> SquareSection(
            section = section,
            isBigSquare = false
        )

        SectionType.BIG_SQUARE_UNDERSCORE, SectionType.BIG_SQUARE_NO_UNDERSCORE -> SquareSection(
            section = section,
            isBigSquare = true
        )

        SectionType.QUEUE -> QueueSection(section = section)
    }
}
