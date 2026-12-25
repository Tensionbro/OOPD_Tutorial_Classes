package Week3_Workshop;

public class Task_5 {
	package Week3_Workshop;

	import java.util.ArrayList;

	// ==========================================
	// CLASS 1: Competitor (Superclass)
	// ==========================================

	class Competitor {

	    protected int competitorID;
	    protected String name;
	    protected double score;

	    // Constructor
	    public Competitor(int competitorID, String name, double score) {
	        this.competitorID = competitorID;
	        this.name = name;
	        this.score = score;
	    }

	    // Getters
	    public int getCompetitorID() {
	        return competitorID;
	    }

	    public String getName() {
	        return name;
	    }

	    // Overall score
	    public double getOverallScore() {
	        return score;
	    }

	    // Full details
	    public String getFullDetails() {
	        return "ID: " + competitorID +
	               ", Name: " + name +
	               ", Score: " + getOverallScore();
	    }
	}


	// ==========================================
	// CLASS 2: AdvancedCompetitor
	// Subclass of Competitor
	// ==========================================

	class AdvancedCompetitor extends Competitor {

	    public AdvancedCompetitor(int competitorID, String name, double score) {
	        super(competitorID, name, score);
	    }

	    // Overriding parent method
	    @Override
	    public double getOverallScore() {
	        return score + 10;
	    }

	    // Child-specific method
	    public void extraTraining() {
	        System.out.println(name + " is receiving extra training.");
	    }
	}


	// ==========================================
	// CLASS 3: ArcheryCompetitor
	// Subclass of Competitor
	// ==========================================

	class ArcheryCompetitor extends Competitor {

	    private int arrowsHit;

	    public ArcheryCompetitor(int competitorID, String name,
	                             double score, int arrowsHit) {

	        super(competitorID, name, score);
	        this.arrowsHit = arrowsHit;
	    }

	    // Overriding getOverallScore()
	    @Override
	    public double getOverallScore() {
	        return score + arrowsHit;
	    }

	    // Archery-specific method
	    public void shootArrow() {
	        System.out.println(name + " is shooting an arrow.");
	    }

	    @Override
	    public String getFullDetails() {
	        return super.getFullDetails() +
	               ", Arrows Hit: " + arrowsHit;
	    }
	}


	// ==========================================
	// CLASS 4: EsportsCompetitor
	// Subclass of Competitor
	// ==========================================

	class EsportsCompetitor extends Competitor {

	    private String gamePlayed;

	    public EsportsCompetitor(int competitorID, String name,
	                             double score, String gamePlayed) {

	        super(competitorID, name, score);
	        this.gamePlayed = gamePlayed;
	    }

	    // Get game played
	    public String getGamePlayed() {
	        return gamePlayed;
	    }

	    // Esports-specific method
	    public void playGame() {
	        System.out.println(name + " is playing " + gamePlayed);
	    }

	    @Override
	    public String getFullDetails() {
	        return super.getFullDetails() +
	               ", Game Played: " + gamePlayed;
	    }
	}


	// ==========================================
	// CLASS 5: ShootingCompetitor
	// Subclass of Competitor
	// ==========================================

	class ShootingCompetitor extends Competitor {

	    private int targetsHit;

	    public ShootingCompetitor(int competitorID, String name,
	                               double score, int targetsHit) {

	        super(competitorID, name, score);
	        this.targetsHit = targetsHit;
	    }

	    // Shooting-specific method
	    public void practiceShooting() {
	        System.out.println(name + " is practicing shooting.");
	    }

	    @Override
	    public String getFullDetails() {
	        return super.getFullDetails() +
	               ", Targets Hit: " + targetsHit;
	    }
	}


	// ==========================================
	// MAIN CLASS
	// TASKS 8–14
	// ==========================================

	public class Main {

	    public static void main(String[] args) {

	        // ==================================
	        // TASK 8: UPCASTING
	        // ==================================

	        System.out.println("===== TASK 8: UPCASTING =====");

	        Competitor c = new AdvancedCompetitor(
	                101, "Rahul", 80
	        );

	        // Calls AdvancedCompetitor version
	        System.out.println("Overall Score: " + c.getOverallScore());

	        /*
	         Explanation:

	         c is a reference of type Competitor.
	         Therefore, it can directly access only methods
	         declared in the Competitor parent class.

	         However, getOverallScore() is overridden in
	         AdvancedCompetitor.

	         Java executes the child class version at runtime.
	        */


	        // ==================================
	        // TASK 9: ARCHERY UPCASTING
	        // ==================================

	        System.out.println("\n===== TASK 9: ARCHERY UPCASTING =====");

	        Competitor archery = new ArcheryCompetitor(
	                102, "Ram", 70, 15
	        );

	        // Calling parent method
	        System.out.println("Overall Score: " +
	                archery.getOverallScore());

	        /*
	         This will produce a compilation error:

	         archery.shootArrow();

	         Because shootArrow() belongs only to
	         ArcheryCompetitor, not Competitor.
	        */


	        // ==================================
	        // TASK 10: ARRAYLIST UPCASTING
	        // ==================================

	        System.out.println("\n===== TASK 10: ARRAYLIST UPCASTING =====");

	        // Creating subclass objects
	        ArcheryCompetitor a1 = new ArcheryCompetitor(
	                103, "Sita", 80, 18
	        );

	        EsportsCompetitor e1 = new EsportsCompetitor(
	                104, "Hari", 90, "Valorant"
	        );

	        ShootingCompetitor s1 = new ShootingCompetitor(
	                105, "Gita", 85, 20
	        );

	        // Upcasting into Competitor references
	        Competitor c1 = a1;
	        Competitor c2 = e1;
	        Competitor c3 = s1;

	        // Creating ArrayList
	        ArrayList<Competitor> competitors = new ArrayList<>();

	        competitors.add(c1);
	        competitors.add(c2);
	        competitors.add(c3);

	        // Displaying all competitor details
	        for (Competitor competitor : competitors) {

	            System.out.println(competitor.getFullDetails());
	        }


	        // ==================================
	        // TASK 11: DOWNCASTING
	        // ==================================

	        System.out.println("\n===== TASK 11: DOWNCASTING =====");

	        // Downcasting Competitor to AdvancedCompetitor
	        AdvancedCompetitor advanced =
	                (AdvancedCompetitor) c;

	        // Calling child-specific method
	        advanced.extraTraining();


	        // ==================================
	        // TASK 12: INSTANCEOF
	        // SAFE DOWNCASTING
	        // ==================================

	        System.out.println("\n===== TASK 12: INSTANCEOF =====");

	        for (Competitor competitor : competitors) {

	            if (competitor instanceof ArcheryCompetitor) {

	                ArcheryCompetitor archer =
	                        (ArcheryCompetitor) competitor;

	                archer.shootArrow();
	            }

	            else if (competitor instanceof EsportsCompetitor) {

	                EsportsCompetitor esports =
	                        (EsportsCompetitor) competitor;

	                esports.playGame();
	            }

	            else if (competitor instanceof ShootingCompetitor) {

	                ShootingCompetitor shooter =
	                        (ShootingCompetitor) competitor;

	                shooter.practiceShooting();
	            }
	        }


	        // ==================================
	        // TASK 13: SAFE ESPORTS DOWNCASTING
	        // ==================================

	        System.out.println("\n===== TASK 13: ESPORTS DOWNCASTING =====");

	        // Upcasting
	        Competitor esportsReference = new EsportsCompetitor(
	                106, "John", 95, "Counter Strike"
	        );

	        // Checking before downcasting
	        if (esportsReference instanceof EsportsCompetitor) {

	            EsportsCompetitor esportsCompetitor =
	                    (EsportsCompetitor) esportsReference;

	            // Calling child-specific method
	            System.out.println("Game Played: " +
	                    esportsCompetitor.getGamePlayed());
	        }


	        // ==================================
	        // TASK 14: CLASSCASTEXCEPTION
	        // ==================================

	        System.out.println("\n===== TASK 14: CLASSCASTEXCEPTION =====");

	        // Object actually refers to ArcheryCompetitor
	        Competitor archeryReference = new ArcheryCompetitor(
	                107, "Mohan", 75, 16
	        );

	        try {

	            // Incorrect downcasting
	            EsportsCompetitor wrongCast =
	                    (EsportsCompetitor) archeryReference;

	            wrongCast.playGame();

	        }

	        catch (ClassCastException ex) {

	            System.out.println("ClassCastException caught!");

	            System.out.println(
	                    "Cannot cast ArcheryCompetitor into EsportsCompetitor."
	            );
	        }

	        System.out.println("\nProgram completed successfully.");
	    }
	}