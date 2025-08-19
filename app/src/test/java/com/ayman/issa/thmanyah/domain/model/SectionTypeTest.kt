package com.ayman.issa.thmanyah.domain.model

import org.junit.Assert.*
import org.junit.Test

class SectionTypeTest {
    
    @Test
    fun `fromString should return TWO_LINES_GRID for 2_lines_grid`() {
        assertEquals(SectionType.TWO_LINES_GRID, SectionType.fromString("2_lines_grid"))
        assertEquals(SectionType.TWO_LINES_GRID, SectionType.fromString("2_LINES_GRID"))
        assertEquals(SectionType.TWO_LINES_GRID, SectionType.fromString("2_lines_grid"))
    }
    
    @Test
    fun `fromString should return SQUARE for square`() {
        assertEquals(SectionType.SQUARE, SectionType.fromString("square"))
        assertEquals(SectionType.SQUARE, SectionType.fromString("SQUARE"))
        assertEquals(SectionType.SQUARE, SectionType.fromString("Square"))
    }
    
    @Test
    fun `fromString should return BIG_SQUARE_UNDERSCORE for big_square`() {
        assertEquals(SectionType.BIG_SQUARE_UNDERSCORE, SectionType.fromString("big_square"))
        assertEquals(SectionType.BIG_SQUARE_UNDERSCORE, SectionType.fromString("BIG_SQUARE"))
        assertEquals(SectionType.BIG_SQUARE_UNDERSCORE, SectionType.fromString("Big_Square"))
    }
    
    @Test
    fun `fromString should return BIG_SQUARE_NO_UNDERSCORE for big space`() {
        assertEquals(SectionType.BIG_SQUARE_NO_UNDERSCORE, SectionType.fromString("big space"))
        assertEquals(SectionType.BIG_SQUARE_NO_UNDERSCORE, SectionType.fromString("BIG SPACE"))
        assertEquals(SectionType.BIG_SQUARE_NO_UNDERSCORE, SectionType.fromString("Big Space"))
    }
    
    @Test
    fun `fromString should return QUEUE for queue`() {
        assertEquals(SectionType.QUEUE, SectionType.fromString("queue"))
        assertEquals(SectionType.QUEUE, SectionType.fromString("QUEUE"))
        assertEquals(SectionType.QUEUE, SectionType.fromString("Queue"))
    }
    
    @Test
    fun `fromString should return QUEUE for unknown values`() {
        assertEquals(SectionType.QUEUE, SectionType.fromString("unknown"))
        assertEquals(SectionType.QUEUE, SectionType.fromString("random"))
        assertEquals(SectionType.QUEUE, SectionType.fromString(""))
        assertEquals(SectionType.QUEUE, SectionType.fromString("invalid_type"))
    }
    
    @Test
    fun `enum values should have correct string values`() {
        assertEquals("2_lines_grid", SectionType.TWO_LINES_GRID.value)
        assertEquals("square", SectionType.SQUARE.value)
        assertEquals("big_square", SectionType.BIG_SQUARE_UNDERSCORE.value)
        assertEquals("big square", SectionType.BIG_SQUARE_NO_UNDERSCORE.value)
        assertEquals("queue", SectionType.QUEUE.value)
    }
}
