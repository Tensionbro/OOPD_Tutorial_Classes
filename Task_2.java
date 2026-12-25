package Week3_Workshop;

// ======================================
// CLASS 1: Name (Immutable Class)
// ======================================

class Name1 {

    // Private final fields
    private final String firstName;
    private final String lastName;

    // Constructor
    public Name1(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getter for firstName
    public String getFirstName() {
        return firstName;
    }

    // Getter for lastName
    public String getLastName() {
        return lastName;
    }

    // Display full name
    public String getFullName() {
        return firstName + " " + lastName;
    }
}


// ======================================
// CLASS 2: Main (Testing Class)
// ======================================

public class Task_2 {

    public static void main(String[] args) {

        // Creating Name object
        Name person = new Name("Rahul", "Yadav");

        // Display original name
        System.out.println("Original Name:");
        System.out.println("First Name: " + person.getFirstName());
        System.out.println("Last Name: " + person.getLastName());

        System.out.println("Full Name: " + person.getFullName());

        // Attempting to change the name
        // person.setFirstName("Ram");
        // This will cause an error because no setter exists.

        // Display name again
        System.out.println("\nAfter Attempting to Change Name:");

        System.out.println("First Name: " + person.getFirstName());
        System.out.println("Last Name: " + person.getLastName());

        System.out.println("Full Name: " + person.getFullName());

        System.out.println("\nName cannot be changed because it is immutable.");
    }
}
