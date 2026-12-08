package dk.ipguide.app

import org.junit.Assert.*
import org.junit.Test

class IpGuideUnitTests {

    @Test
    fun testValidCvrLookup() {
        val company = CvrRegister.lookup("38602980")
        assertNotNull(company)
        assertEquals("Joe & The Juice A/S", company?.companyName)
        assertEquals("Østergade 13", company?.street)
        assertEquals("1100", company?.postalCode)
        assertEquals("København K", company?.city)
    }

    @Test
    fun testInvalidCvrLookup() {
        val company = CvrRegister.lookup("123")
        assertNull(company)
    }

    @Test
    fun testDatabaseCvrLookup() {
        val company = CvrRegister.lookup("38268370")
        assertNotNull(company)
        assertEquals("Patent- og Varemærkestyrelsen", company?.companyName)
    }

    @Test
    fun testValidPostalCodeLookup() {
        assertEquals("København K", DanishPostalCodes.getCityName("1000"))
        assertEquals("Aarhus C", DanishPostalCodes.getCityName("8000"))
        assertEquals("Odense C", DanishPostalCodes.getCityName("5000"))
        assertEquals("Aalborg", DanishPostalCodes.getCityName("9000"))
    }

    @Test
    fun testRangePostalCodeLookup() {
        assertEquals("Hillerød", DanishPostalCodes.getCityName("3400"))
    }

    @Test
    fun testInvalidPostalCodeLookup() {
        assertNull(DanishPostalCodes.getCityName("123"))
        assertNull(DanishPostalCodes.getCityName("abcd"))
    }
}
