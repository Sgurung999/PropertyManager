/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: JUnit tests for the menu of PropertyDriver. Each test
 *              gives the driver typed input and checks what it prints.
 * Due: 12/20/2026
 * Platform/compiler: Eclipse IDE / Java
 * I pledge that I have completed the programming assignment
 * independently. I have not copied the code from a student or
 * any source. I have not given my code to any student.
 * Print your Name here: Samik Gurung
 */

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

public class PropertyDriverJUnitTestStudent {

    private String runDriver(String typedInput) {
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(typedInput.getBytes()));
            System.setOut(new PrintStream(captured));
            PropertyDriver.main(new String[0]);
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
        return captured.toString();
    }

    @Test
    public void testExitPrintsProgrammerName() {
        String output = runDriver("4\n");
        assertTrue(output.contains("Assignment 4: Property Manager"));
        assertTrue(output.contains("Programmer: Samik Gurung"));
    }

    @Test
    public void testAddPropertyShowsIndex() {
        String output = runDriver("1\nHilltop\nBowie\n1200\nIvy\n4\n");
        assertTrue(output.contains("Property added at index 0."));
    }

    @Test
    public void testDisplayAndTotalRent() {
        String output = runDriver("1\nHilltop\nBowie\n1200\nIvy\n"
                + "1\nRiver Inn\nLaurel\n800.50\nNoel\n2\n3\n4\n");
        assertTrue(output.contains("Management Company: Campus Realty (Tax ID: 123-45-6789)"));
        assertTrue(output.contains("0: Hilltop, Bowie, Rent: $1200.00, Owner: Ivy"));
        assertTrue(output.contains("1: River Inn, Laurel, Rent: $800.50, Owner: Noel"));
        assertTrue(output.contains("Total Rent: $2000.50"));
        assertTrue(output.contains("Total rent: $2000.50"));
    }

    @Test
    public void testInvalidMenuChoice() {
        String output = runDriver("7\nabc\n4\n");
        assertTrue(output.contains("Invalid choice. Enter a number from 1 to 4."));
    }

    @Test
    public void testInvalidRentIsAskedAgain() {
        String output = runDriver("1\nHilltop\nBowie\nlots\n-50\n950\nIvy\n4\n");
        assertTrue(output.contains("Invalid rent. Enter a number that is 0 or more."));
        assertTrue(output.contains("Property added at index 0."));
    }

    @Test
    public void testSixthPropertyIsRejected() {
        StringBuilder typed = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            typed.append("1\nP").append(i).append("\nCity\n100\nOwner\n");
        }
        typed.append("4\n");
        String output = runDriver(typed.toString());
        assertTrue(output.contains("Property added at index 4."));
        assertTrue(output.contains("The company is full."));
    }

    @Test
    public void testCopyConstructorDemonstration() {
        String output = runDriver("1\nHilltop\nBowie\n1200\nIvy\n4\n");
        assertTrue(output.contains("Backup copy of Campus Realty made. Properties: 1, total rent: $1200.00."));
    }

    @Test
    public void testEndOfInputStillEnds() {
        String output = runDriver("");
        assertTrue(output.contains("Programmer: Samik Gurung"));
        assertFalse(output.contains("Exception"));
    }
}
