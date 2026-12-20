/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: JUnit tests for the constructors, copy constructor,
 *              getters, setters and toString of Property.
 * Due: 12/20/2026
 * Platform/compiler: Eclipse IDE / Java
 * I pledge that I have completed the programming assignment
 * independently. I have not copied the code from a student or
 * any source. I have not given my code to any student.
 * Print your Name here: Samik Gurung
 */

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PropertyJUnitTestStudent {
    private Property property;

    @BeforeEach
    public void setUp() {
        property = new Property("Lakeview Loft", "Silver Spring", 1850.5, "Dana Lee");
    }

    @Test
    public void testDefaultConstructor() {
        Property empty = new Property();
        assertEquals("", empty.getPropertyName());
        assertEquals("", empty.getCity());
        assertEquals(0.0, empty.getRentAmount(), 0.001);
        assertEquals("", empty.getOwner());
    }

    @Test
    public void testParameterizedConstructor() {
        assertEquals("Lakeview Loft", property.getPropertyName());
        assertEquals("Silver Spring", property.getCity());
        assertEquals(1850.5, property.getRentAmount(), 0.001);
        assertEquals("Dana Lee", property.getOwner());
    }

    @Test
    public void testCopyConstructorCopiesValues() {
        Property copy = new Property(property);
        assertNotSame(property, copy);
        assertEquals(property.getPropertyName(), copy.getPropertyName());
        assertEquals(property.getCity(), copy.getCity());
        assertEquals(property.getRentAmount(), copy.getRentAmount(), 0.001);
        assertEquals(property.getOwner(), copy.getOwner());
    }

    @Test
    public void testCopyIsIndependentOfOriginal() {
        Property copy = new Property(property);
        property.setRentAmount(2500.0);
        property.setCity("Bethesda");
        assertEquals(1850.5, copy.getRentAmount(), 0.001);
        assertEquals("Silver Spring", copy.getCity());
    }

    @Test
    public void testSetters() {
        property.setPropertyName("Garden Flat");
        property.setCity("Germantown");
        property.setRentAmount(990.0);
        property.setOwner("Omar Reyes");
        assertEquals("Garden Flat", property.getPropertyName());
        assertEquals("Germantown", property.getCity());
        assertEquals(990.0, property.getRentAmount(), 0.001);
        assertEquals("Omar Reyes", property.getOwner());
    }

    @Test
    public void testToString() {
        assertEquals("Lakeview Loft, Silver Spring, Rent: $1850.50, Owner: Dana Lee",
                property.toString());
    }

    @Test
    public void testToStringOfDefaultProperty() {
        assertEquals(", , Rent: $0.00, Owner: ", new Property().toString());
    }
}
