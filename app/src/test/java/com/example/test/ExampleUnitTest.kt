package com.example.test

import org.junit.Test
import org.junit.Assert.*
import java.util.regex.Pattern

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun stringFormat_isCorrect() {
        val expected = "Hello, Interactive World!"
        assertTrue(expected.contains("Interactive"))
        assertEquals(25, expected.length)
    }

    @Test
    fun regex_matchesPattern() {
        val pattern = Pattern.compile("^[A-Z][a-z]+, [A-Z][a-z]+ [A-Z][a-z]+!$")
        val matcher = pattern.matcher("Hello, Interactive World!")
        assertTrue(matcher.matches())
    }
}
