package Week3_Workshop;

// ==========================================
// CLASS 1: Name (Immutable Class)
// ==========================================

class Name {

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

    // Get full name
    public String getFullName() {
        return firstName + " " + lastName;
    }
}


// ==========================================
// CLASS 2: XXXCompetitor
// ==========================================

class XXXCompetitor {

    // Private fields
    private int competitorID;
    private Name name;
    private String level;
    private String country;

    // Constructor
    public XXXCompetitor(int competitorID, Name name,
                         String level, String country) {

        setCompetitorID(competitorID);
        setName(name);
        setLevel(level);
        setCountry(country);
    }

    // Getter and Setter for competitorID
    public int getCompetitorID() {
        return competitorID;
    }

    public void setCompetitorID(int competitorID) {

        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            System.out.println("Error: Competitor ID cannot be negative.");
        }
    }

    // Getter and Setter for name
    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    // Getter and Setter for level
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {

        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {

            this.level = level;

        } else {
            System.out.println("Invalid level!");
        }
    }

    // Getter and Setter for country
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Overall Score
    public double getOverallScore() {
        return 0.0;
    }

    // Display competitor details
    public void displayDetails() {

        System.out.println("Competitor ID: " + competitorID);
        System.out.println("Name: " + name.getFullName());
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
        System.out.println("Overall Score: " + getOverallScore());
    }
}


// ==========================================
// CLASS 3: Main (Testing Class)
// ==========================================

public class Task_1 {

    public static void main(String[] args) {

        // Creating Name object
        Name name1 = new Name("Rahul", "Yadav");

        // Creating Competitor object
        XXXCompetitor competitor1 =
                new XXXCompetitor(101, name1, "Beginner", "Nepal");

        // Display original details
        System.out.println("===== Original Details =====");

        competitor1.displayDetails();

        // Updating allowed fields
        System.out.println("\n===== Updating Details =====");

        competitor1.setLevel("Advanced");
        competitor1.setCountry("India");

        competitor1.displayDetails();

        // Testing validation
        System.out.println("\n===== Testing Validation =====");

        // Negative ID test
        competitor1.setCompetitorID(-10);

        // Invalid level test
        competitor1.setLevel("Professional");

        // Display final details
        System.out.println("\n===== Final Details =====");

        competitor1.displayDetails();
    }
}
