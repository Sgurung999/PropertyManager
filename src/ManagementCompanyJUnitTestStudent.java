/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: JUnit tests for adding properties, total rent, the full
 *              array and the deep copy constructor of ManagementCompany.
 * Due: 12/20/2026
 * Platform/compiler: Eclipse IDE / Java
 * I pledge that I have completed the programming assignment
 * independently. I have not copied the code from a student or
 * any source. I have not given my code to any student.
 * Print your Name here: Samik Gurung
 */

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ManagementCompanyJUnitTestStudent {
    private ManagementCompany company;

    @BeforeEach
    public void setUp() {
        company = new ManagementCompany("Metro Homes", "98-7654321");
    }

    @Test
    public void testConstructorStartsEmpty() {
        assertEquals("Metro Homes", company.getName());
        assertEquals("98-7654321", company.getTaxId());
        assertEquals(0, company.getPropertyCount());
        assertEquals(0.0, company.totalRent(), 0.001);
    }

    @Test
    public void testAddPropertyReturnsIndexes() {
        assertEquals(0, company.addProperty(new Property("A", "Bowie", 900.0, "Ann")));
        assertEquals(1, company.addProperty(new Property("B", "Bowie", 1100.0, "Ben")));
        assertEquals(2, company.addProperty(new Property("C", "Laurel", 1300.0, "Cy")));
        assertEquals(3, company.getPropertyCount());
    }

    @Test
    public void testTotalRent() {
        company.addProperty(new Property("A", "Bowie", 900.25, "Ann"));
        company.addProperty(new Property("B", "Bowie", 1100.50, "Ben"));
        company.addProperty(new Property("C", "Laurel", 1300.0, "Cy"));
        assertEquals(3300.75, company.totalRent(), 0.001);
    }

    @Test
    public void testAddPropertyWhenFullReturnsMinusOne() {
        for (int i = 0; i < ManagementCompany.MAX_PROPERTIES; i++) {
            assertEquals(i, company.addProperty(new Property("P" + i, "City", 500.0, "Owner")));
        }
        assertEquals(-1, company.addProperty(new Property("Extra", "City", 700.0, "Owner")));
        assertEquals(ManagementCompany.MAX_PROPERTIES, company.getPropertyCount());
        assertEquals(500.0 * ManagementCompany.MAX_PROPERTIES, company.totalRent(), 0.001);
    }

    @Test
    public void testAddNullPropertyReturnsMinusTwo() {
        assertEquals(-2, company.addProperty(null));
        assertEquals(0, company.getPropertyCount());
    }

    @Test
    public void testAddPropertyStoresACopy() {
        Property original = new Property("A", "Bowie", 900.0, "Ann");
        company.addProperty(original);
        original.setRentAmount(5000.0);
        assertEquals(900.0, company.totalRent(), 0.001);
        assertNotSame(original, company.getProperty(0));
    }

    @Test
    public void testGetPropertyOutOfRangeReturnsNull() {
        company.addProperty(new Property("A", "Bowie", 900.0, "Ann"));
        assertNull(company.getProperty(-1));
        assertNull(company.getProperty(1));
        assertEquals("A", company.getProperty(0).getPropertyName());
    }

    @Test
    public void testCopyConstructorIsDeepCopy() {
        company.addProperty(new Property("A", "Bowie", 900.0, "Ann"));
        company.addProperty(new Property("B", "Laurel", 1100.0, "Ben"));
        ManagementCompany copy = new ManagementCompany(company);

        assertEquals(company.getName(), copy.getName());
        assertEquals(company.getTaxId(), copy.getTaxId());
        assertEquals(2, copy.getPropertyCount());
        assertEquals(2000.0, copy.totalRent(), 0.001);

        company.addProperty(new Property("C", "Bowie", 800.0, "Cy"));
        assertEquals(2, copy.getPropertyCount());
        assertEquals(2000.0, copy.totalRent(), 0.001);
    }

    @Test
    public void testToString() {
        company.addProperty(new Property("A", "Bowie", 900.0, "Ann"));
        company.addProperty(new Property("B", "Laurel", 1100.0, "Ben"));
        String expected = "Management Company: Metro Homes (Tax ID: 98-7654321)\n"
                + "Properties:\n"
                + "0: A, Bowie, Rent: $900.00, Owner: Ann\n"
                + "1: B, Laurel, Rent: $1100.00, Owner: Ben\n"
                + "Total Rent: $2000.00";
        assertEquals(expected, company.toString());
    }
}
