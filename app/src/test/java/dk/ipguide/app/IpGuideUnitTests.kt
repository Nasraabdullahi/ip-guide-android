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

    @Test
    fun testCvrValidation() {
        val draftValid = ApplicationDraft(cvrNumber = "12345678")
        assertTrue(draftValid.isCvrValid())

        val draftInvalid = ApplicationDraft(cvrNumber = "123")
        assertFalse(draftInvalid.isCvrValid())
    }

    @Test
    fun testIpRightsDtoPolymorphism() {
        val patentRight = IpRightsDto(type = "Patent", patentNumber = "PAT-123")
        assertEquals("Patent", patentRight.type)
        assertEquals("PAT-123", patentRight.patentNumber)

        val designRight = IpRightsDto(type = "Design", designNumber = "DES-456")
        assertEquals("Design", designRight.type)
        assertEquals("DES-456", designRight.designNumber)

        val trademarkRight = IpRightsDto(type = "Trademark", brandName = "BrandX")
        assertEquals("Trademark", trademarkRight.type)
        assertEquals("BrandX", trademarkRight.brandName)
    }

    @Test
    fun testPaymentRequestDtoCreation() {
        val paymentReq = PaymentRequestDto(
            applicationId = "31",
            applicantName = "Test",
            amount = 3000.0,
            category = "PATENT",
            protectionYears = 10,
            isPaidNow = false
        )
        assertEquals("31", paymentReq.applicationId)
        assertEquals(3000.0, paymentReq.amount, 0.01)
        assertFalse(paymentReq.isPaidNow)
    }

    @Test
    fun testTrademarkApplicationDtoSerialization() {
        val applicant = ApplicantDto(id = 1, name = "John Doe", cvrNumber = "12345678", address = "Vej 1", email = "john@example.com")
        val ipRights = IpRightsDto(type = "Trademark", brandName = "TestBrand", registrationNumber = "TM-001")
        val appDto = TrademarkApplicationDto(
            id = null,
            applicantId = 1,
            status = "Under udarbejdelse",
            trademarkName = "TestBrand",
            trademarkType = "Ordmærke",
            imagePath = null,
            applicant = applicant,
            applicationClasses = listOf(ApplicationClassDto(id = 1, classNumber = 9, description = "Software")),
            ipRights = ipRights
        )

        val gson = com.google.gson.Gson()
        val json = gson.toJson(appDto)
        assertNotNull(json)
        assertTrue(json.contains("TestBrand"))
        assertTrue(json.contains("Trademark"))
    }

    @Test
    fun testInvoiceDtoProperties() {
        val invoice = InvoiceDto(id = 1, journalNumber = "PVS-2026-12345", amount = 2000.0, dueDate = "2027-01-01", status = "Pending")
        assertEquals(1, invoice.id)
        assertEquals("PVS-2026-12345", invoice.journalNumber)
        assertEquals(2000.0, invoice.amount, 0.01)
    }

    @Test
    fun testReceiptDtoProperties() {
        val receipt = ReceiptDto(
            journalNumber = "PVS-2026-12345",
            receivedDate = "2026-12-28",
            applicantName = "John Doe",
            trademarkName = "TestBrand",
            totalAmount = 2000.0,
            paymentStatus = "Paid",
            mitIdReference = "MitID-OK"
        )
        assertEquals("PVS-2026-12345", receipt.journalNumber)
        assertEquals("John Doe", receipt.applicantName)
        assertEquals("MitID-OK", receipt.mitIdReference)
    }
}
