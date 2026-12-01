package com.kuwwat.yazmuhammedow

import org.junit.Assert.assertEquals
import org.junit.Test

class FoldTest {
    @Test
    fun turkmenLettersFoldToPlainLatin() {
        assertEquals("yene-de, kakamyn jany sag bolsun!", fold("Ýene-de, kakamyň jany sag bolsun!"))
        assertEquals("gul guncasy sohle alem yuz zurnal", fold("Gül gunçasy şöhle älem ýüz žurnal"))
    }
}
