package Week3_Workshop;

// ==========================================
// CLASS 1: Name (Immutable Class)
// ==========================================

class Name2 {

    private final String firstName;
    private final String lastName;

    // Constructor
    public Name2(String firstName, String lastName) {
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

    public String getFullName() {
        return firstName + " " + lastName;
    }
}


// ==========================================
// CLASS 2: XXXCompetitor (Parent Class)
// ==========================================

class XXXCompetitor2 {

    private int competitorID;
    private Name name;
    private String level;
    private String country;

    protected double[] scores;

    // Constructor
    public XXXCompetitor2(int competitorID, Name name,
                         String level, String country,
                         double[] scores) {

        setCompetitorID(competitorID);
        setName(name);
        setLevel(level);
        setCountry(country);
        setScores(scores);
    }

    // Getter and Setter for competitorID
    public int getCompetitorID() {
        return competitorID;
    }

    public void setCompetitorID(int competitorID) {
        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            throw new IllegalArgumentException(
                "Competitor ID cannot be negative."
            );
        }
    }

    // Getter and Setter for name
    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        if (name != null) {
            this.name = name;
        } else {
            throw new IllegalArgumentException(
                "Name cannot be null."
            );
        }
    }

    // Getter and Setter for level
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {

        if (level != null &&
            (level.equals("Beginner") ||
             level.equals("Intermediate") ||
             level.equals("Advanced"))) {

            this.level = level;

        } else {
            throw new IllegalArgumentException(
                "Invalid Level! Use Beginner, Intermediate or Advanced."
            );
        }
    }

    // Getter and Setter for country
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Getter and Setter for scores
    public double[] getScores() {
        return scores.clone();
    }

    public void setScores(double[] scores) {

        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException(
                "Scores cannot be empty."
            );
        }

        this.scores = scores.clone();
    }


    // ======================================
    // METHOD 1: Average Score (Overloading)
    // ======================================

    public double getOverallScore(double[] scores) {

        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException(
                "Scores cannot be empty."
            );
        }

        double total = 0;

        for (double score : scores) {
            total += score;
        }

        return total / scores.length;
    }


    // ======================================
    // METHOD 2: Weighted Average (Overloading)
    // ======================================

    public double getOverallScore(double[] scores,
                                  double[] weights) {

        if (scores == null || weights == null ||
            scores.length == 0 ||
            scores.length != weights.length) {

            throw new IllegalArgumentException(
                "Invalid scores or weights."
            );
        }

        double total = 0;
        double totalWeight = 0;

        for (int i = 0; i < scores.length; i++) {

            if (weights[i] < 0) {
                throw new IllegalArgumentException(
                    "Weights cannot be negative."
                );
            }

            total += scores[i] * weights[i];
            totalWeight += weights[i];
        }

        if (totalWeight == 0) {
            throw new IllegalArgumentException(
                "Total weight cannot be zero."
            );
        }

        return total / totalWeight;
    }


    // ======================================
    // METHOD 3: Overall Score (Overriding)
    // ======================================

    public double getOverallScore() {

        double[] weights = {1, 1, 1};

        return getOverallScore(scores, weights);
    }


    // Display Competitor Details
    public void displayDetails() {

        System.out.println("Competitor ID: " + competitorID);
        System.out.println("Name: " + name.getFullName());
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
        System.out.println("Overall Score: " + getOverallScore());
    }
}


// ==========================================
// CLASS 3: BeginnerCompetitor
// ==========================================

class BeginnerCompetitor extends XXXCompetitor2 {

    public BeginnerCompetitor(int id, Name name,
                               String level, String country,
                               double[] scores) {

        super(id, name, level, country, scores);
    }

    @Override
    public double getOverallScore() {

        double[] weights = {0.5, 0.3, 0.2};

        return getOverallScore(scores, weights);
    }
}


// ==========================================
// CLASS 4: IntermediateCompetitor
// ==========================================

class IntermediateCompetitor extends XXXCompetitor2 {

    public IntermediateCompetitor(int id, Name name,
                                  String level, String country,
                                  double[] scores) {

        super(id, name, level, country, scores);
    }

    @Override
    public double getOverallScore() {

        double[] weights = {0.3, 0.4, 0.3};

        return getOverallScore(scores, weights);
    }
}


// ==========================================
// CLASS 5: AdvancedCompetitor
// ==========================================

class AdvancedCompetitor extends XXXCompetitor2 {

    public AdvancedCompetitor(int id, Name name,
                              String level, String country,
                              double[] scores) {

        super(id, name, level, country, scores);
    }

    @Override
    public double getOverallScore() {

        double[] weights = {0.2, 0.3, 0.5};

        return getOverallScore(scores, weights);
    }
}


// ==========================================
// CLASS 6: Main Testing Class
// ==========================================

public class Task_3 {

    public static void main(String[] args) {

        // Creating Name object
        Name name1 = new Name("Rahul", "Yadav");

        // Creating scores array
        double[] scores = {80, 90, 70};


        // Creating competitor objects
        BeginnerCompetitor beginner =
            new BeginnerCompetitor(
                101, name1, "Beginner", "Nepal", scores
            );

        IntermediateCompetitor intermediate =
            new IntermediateCompetitor(
                102,
                new Name("Ram", "Sharma"),
                "Intermediate",
                "India",
                scores
            );

        AdvancedCompetitor advanced =
            new AdvancedCompetitor(
                103,
                new Name("Hari", "Thapa"),
                "Advanced",
                "Nepal",
                scores
            );


        // ======================================
        // TEST 1: METHOD OVERRIDING
        // ======================================

        System.out.println("===== METHOD OVERRIDING =====");

        System.out.println(
            "Beginner Score: " +
            beginner.getOverallScore()
        );

        System.out.println(
            "Intermediate Score: " +
            intermediate.getOverallScore()
        );

        System.out.println(
            "Advanced Score: " +
            advanced.getOverallScore()
        );


        // ======================================
        // TEST 2: RUNTIME POLYMORPHISM
        // ======================================

        System.out.println("\n===== RUNTIME POLYMORPHISM =====");

        XXXCompetitor2 c = new AdvancedCompetitor(
            104,
            new Name("Sita", "Karki"),
            "Advanced",
            "Nepal",
            scores
        );

        System.out.println(
            "Overall Score: " + c.getOverallScore()
        );


        // ======================================
        // TEST 3: METHOD OVERLOADING
        // ======================================

        System.out.println("\n===== METHOD OVERLOADING =====");

        // Average Score
        double average = c.getOverallScore(scores);

        System.out.println(
            "Average Score: " + average
        );

        // Weighted Average
        double[] weights = {0.2, 0.3, 0.5};

        double weightedAverage =
            c.getOverallScore(scores, weights);

        System.out.println(
            "Weighted Average: " + weightedAverage
        );


        // ======================================
        // TEST 4: DISPLAY COMPETITOR DETAILS
        // ======================================

        System.out.println("\n===== COMPETITOR DETAILS =====");

        beginner.displayDetails();

        System.out.println();

        intermediate.displayDetails();

        System.out.println();

        advanced.displayDetails();


        // ======================================
        // TEST 5: TEST VALIDATION
        // ======================================

        System.out.println("\n===== VALIDATION TEST =====");

        try {
            beginner.setCompetitorID(-5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            beginner.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
