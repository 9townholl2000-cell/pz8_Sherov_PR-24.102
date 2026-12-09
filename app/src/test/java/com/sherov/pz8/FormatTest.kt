package com.sherov.pz8

import com.sherov.pz8.ui.formatDate
import com.sherov.pz8.ui.formatTime
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class FormatTest {
    private val moment = LocalDateTime.of(2026, 3, 5, 9, 4, 7)

    @Test
    fun timeHasTwoDigitsInEachPart() {
        assertEquals("09:04:07", formatTime(moment))
    }

    @Test
    fun dateHasFullMonthNameAndFourDigitYear() {
        assertEquals("5 марта 2026", formatDate(moment))
    }
}
