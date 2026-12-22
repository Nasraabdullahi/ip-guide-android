package dk.ipguide.app

import org.junit.Assert.*
import org.junit.Test

class IpGuideUnitTests {

    @Test
    fun testDraftValidation() {
        val draft = ApplicationDraft()
        val result = draft.validate()
        assertFalse(result.isValid)
        assertTrue(result.errors.isNotEmpty())
    }

    @Test
    fun testEmailValidation() {
        val draft = ApplicationDraft(applicantEmail = "test@example.com")
        assertTrue(draft.isEmailValid())

        val draftInvalid = ApplicationDraft(applicantEmail = "invalid-email")
        assertFalse(draftInvalid.isEmailValid())
    }
}
