package Week3_Workshop;

// ==========================================
// CLASS 1: XXXCompetitor
// Task 6: Final competitorID
// ==========================================

class XXXCompetitor4 {

    private final int competitorID;

    private String name;
    private String level;
    private String country;

    // Constructor
    public XXXCompetitor4(int competitorID, String name,
                         String level, String country) {

        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
    }

    // Getters
    public int getCompetitorID() {
        return competitorID;
    }

    public String getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Display competitor details
    public void displayCompetitor() {

        System.out.println("Competitor ID: " + competitorID);
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
    }
}


// ==========================================
// CLASS 2: CompetitionRules
// Task 7: Final method
// ==========================================

class CompetitionRules {

    // Final method
    public final void displayRules() {

        System.out.println("\nCompetition Rules:");
        System.out.println("1. All competitors must register.");
        System.out.println("2. Follow the competition instructions.");
        System.out.println("3. Respect other competitors.");
        System.out.println("4. Cheating is not allowed.");
    }
}


// ==========================================
// CLASS 3: AdvancedCompetition
// Child class
// ==========================================

class AdvancedCompetition extends CompetitionRules {

    // Cannot override displayRules() because it is final.

    /*
    @Override
    public void displayRules() {
        System.out.println("Advanced competition rules.");
    }
    */

}


// ==========================================
// MAIN CLASS
// ==========================================

public class Task_4 {

    public static void main(String[] args) {

        // Task 6: Testing final competitorID

        System.out.println("===== TASK 6: FINAL VARIABLE =====");

        XXXCompetitor4 c1 = new XXXCompetitor4(
                101, "Rahul", "Advanced", "Nepal"
        );

        c1.displayCompetitor();

        // Changing other fields is allowed
        c1.setName("Rahul Yadav");

        System.out.println("\nAfter updating name:");
        c1.displayCompetitor();

        // Compilation error if uncommented:
        // c1.competitorID = 102;

        // Task 7: Testing final method

        System.out.println("\n===== TASK 7: FINAL METHOD =====");

        AdvancedCompetition competition =
                new AdvancedCompetition();

        competition.displayRules();

    }
}