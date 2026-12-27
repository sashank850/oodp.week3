
package week3.workshop;

public final class Name {

    // Private final fields
    private final String firstName;
    private final String lastName;

    // Constructor
    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    // Display full name
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
