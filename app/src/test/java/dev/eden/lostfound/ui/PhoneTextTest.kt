package dev.eden.lostfound.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PhoneTextTest {

    @Test
    fun digitsDashAndLeadingPlusAreAllowed() {
        assertTrue(isPhoneText(""))
        assertTrue(isPhoneText("054-1234567"))
        assertTrue(isPhoneText("+972541234567"))
    }

    @Test
    fun lettersAndOtherSignsAreRefused() {
        assertFalse(isPhoneText("054abc"))
        assertFalse(isPhoneText("phone"))
        assertFalse(isPhoneText("054+123"))
        assertFalse(isPhoneText("054 123"))
    }
}
