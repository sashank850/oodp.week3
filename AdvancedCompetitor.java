
package week3.workshop;

public class AdvancedCompetitor extends ShashankCompetitor {

    // Default constructor
    public AdvancedCompetitor() {
        super();
    }

    // Constructor with competitor ID
    public AdvancedCompetitor(int competitorID) {
        super(competitorID);
    }

    // Override overall score
    @Override
    public double getOverallScore() {
        return getOverallScore(getScores(), "Advanced");
    }

    // Question 11: Child-specific method
    public void extraTraining() {
        System.out.println("Advanced extra training completed.");
    }
}
