package com.ayman.issa.thmanyah.domain.model

enum class SectionType(val value: String) {
    TWO_LINES_GRID("2_lines_grid"),
    SQUARE("square"),
    BIG_SQUARE_UNDERSCORE("big_square"),
    BIG_SQUARE_NO_UNDERSCORE("big square"),
    QUEUE("queue");

    companion object {
        fun fromString(value: String): SectionType {
            return when (value.lowercase()) {
                "2_lines_grid" -> TWO_LINES_GRID
                "square" -> SQUARE
                "big_square" -> BIG_SQUARE_UNDERSCORE
                "big space" -> BIG_SQUARE_NO_UNDERSCORE
                "queue" -> QUEUE
                else -> QUEUE
            }
        }
    }
}
