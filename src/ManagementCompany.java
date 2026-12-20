/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Represents a company that manages up to five properties
 *              stored in an array (aggregation).
 * Due: 12/20/2026
 * Platform/compiler: Eclipse IDE / Java
 * I pledge that I have completed the programming assignment
 * independently. I have not copied the code from a student or
 * any source. I have not given my code to any student.
 * Print your Name here: Samik Gurung
 */

import java.util.Locale;

public class ManagementCompany {
    public static final int MAX_PROPERTIES = 5;

    private String name;
    private String taxId;
    private Property[] properties;
    private int propertyCount;

    /**
     * Creates a company with no properties.
     *
     * @param name the name of the company
     * @param taxId the tax identification number of the company
     */
    public ManagementCompany(String name, String taxId) {
        this.name = name;
        this.taxId = taxId;
        this.properties = new Property[MAX_PROPERTIES];
        this.propertyCount = 0;
    }

    /**
     * Creates a company that is a deep copy of another company. Every
     * property is copied, so the two companies share no property objects.
     *
     * @param other the company to copy
     */
    public ManagementCompany(ManagementCompany other) {
        this(other.name, other.taxId);
        for (int i = 0; i < other.propertyCount; i++) {
            this.properties[i] = new Property(other.properties[i]);
        }
        this.propertyCount = other.propertyCount;
    }

    /**
     * Adds a copy of the given property to the next free place in the array.
     *
     * @param p the property to add
     * @return the index where it was stored, -1 if the array is full, or -2
     *         if p is null
     */
    public int addProperty(Property p) {
        if (p == null) {
            return -2;
        }
        if (propertyCount >= MAX_PROPERTIES) {
            return -1;
        }
        properties[propertyCount] = new Property(p);
        propertyCount++;
        return propertyCount - 1;
    }

    /**
     * Adds up the rent of every property in the company.
     *
     * @return the total monthly rent
     */
    public double totalRent() {
        double total = 0.0;
        for (int i = 0; i < propertyCount; i++) {
            total += properties[i].getRentAmount();
        }
        return total;
    }

    /**
     * @return the number of properties currently stored
     */
    public int getPropertyCount() {
        return propertyCount;
    }

    /**
     * @return the name of the company
     */
    public String getName() {
        return name;
    }

    /**
     * @return the tax identification number of the company
     */
    public String getTaxId() {
        return taxId;
    }

    /**
     * Gives a copy of the property at an index, so the caller cannot change
     * the company's own property.
     *
     * @param index the position in the array
     * @return a copy of the property, or null if the index is not in use
     */
    public Property getProperty(int index) {
        if (index < 0 || index >= propertyCount) {
            return null;
        }
        return new Property(properties[index]);
    }

    /**
     * Summarizes the company, each of its properties and the total rent.
     *
     * @return the company as text
     */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder();
        text.append("Management Company: ").append(name)
            .append(" (Tax ID: ").append(taxId).append(")\n");
        text.append("Properties:\n");
        for (int i = 0; i < propertyCount; i++) {
            text.append(i).append(": ").append(properties[i]).append("\n");
        }
        text.append(String.format(Locale.US, "Total Rent: $%.2f", totalRent()));
        return text.toString();
    }
}
