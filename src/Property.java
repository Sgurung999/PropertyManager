/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Represents one rental property with a name, city,
 *              monthly rent and owner.
 * Due: 12/20/2026
 * Platform/compiler: Eclipse IDE / Java
 * I pledge that I have completed the programming assignment
 * independently. I have not copied the code from a student or
 * any source. I have not given my code to any student.
 * Print your Name here: Samik Gurung
 */

import java.util.Locale;

public class Property {
    private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;

    /**
     * Creates a property with empty text fields and a rent of zero.
     */
    public Property() {
        this("", "", 0.0, "");
    }

    /**
     * Creates a property from the given values.
     *
     * @param propertyName the name of the property
     * @param city the city where the property is located
     * @param rentAmount the monthly rent
     * @param owner the name of the owner
     */
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
    }

    /**
     * Creates a new property that has the same values as another property.
     *
     * @param other the property to copy
     */
    public Property(Property other) {
        this(other.propertyName, other.city, other.rentAmount, other.owner);
    }

    /**
     * @return the name of the property
     */
    public String getPropertyName() {
        return propertyName;
    }

    /**
     * @param propertyName the new name of the property
     */
    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    /**
     * @return the city of the property
     */
    public String getCity() {
        return city;
    }

    /**
     * @param city the new city of the property
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * @return the monthly rent
     */
    public double getRentAmount() {
        return rentAmount;
    }

    /**
     * @param rentAmount the new monthly rent
     */
    public void setRentAmount(double rentAmount) {
        this.rentAmount = rentAmount;
    }

    /**
     * @return the name of the owner
     */
    public String getOwner() {
        return owner;
    }

    /**
     * @param owner the new owner name
     */
    public void setOwner(String owner) {
        this.owner = owner;
    }

    /**
     * Builds the text shown for the property, for example
     * "Property-1, Rockville, Rent: $3500.00, Owner: Joe".
     *
     * @return the property as text
     */
    @Override
    public String toString() {
        return String.format(Locale.US, "%s, %s, Rent: $%.2f, Owner: %s",
                propertyName, city, rentAmount, owner);
    }
}
