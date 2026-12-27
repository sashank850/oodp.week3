
package week3.workshop;

public class ShashankCompetitor {

    // QUESTION 6: competitorID is final
    private final int competitorID;

    private Name name;
    private String level;
    private String country;
    private int[] scores = new int[0];

    // Default constructor
    public ShashankCompetitor() {
        this.competitorID = 0;
    }

    // Constructor with validation
    public ShashankCompetitor(int competitorID) {
        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            this.competitorID = 0;
            System.out.println("Invalid Competitor ID! ID set to 0.");
        }
    }

    // Getters
    public int getCompetitorID() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    public int[] getScores() {
        return scores.clone();
    }

    // Setters
    public void setName(Name name) {
        this.name = name;
    }

    public void setLevel(String level) {
        if ("Beginner".equals(level)
                || "Intermediate".equals(level)
                || "Advanced".equals(level)) {
            this.level = level;
        } else {
            System.out.println("Invalid Level!");
        }
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setScores(int[] scores) {
        if (scores != null) {
            this.scores = scores.clone();
        }
    }

    // Overall score
    public double getOverallScore() {
        return getOverallScore(scores);
    }

    // Average score
    public double getOverallScore(int[] scores) {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }

        int total = 0;

        for (int score : scores) {
            total += score;
        }

        return (double) total / scores.length;
    }

    // Weighted average score
    public double getOverallScore(int[] scores, String level) {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }

        double total = 0;
        double totalWeight = 0;

        for (int i = 0; i < scores.length; i++) {
            double weight = 1;

            if ("Intermediate".equals(level)) {
                weight = i + 1;
            } else if ("Advanced".equals(level)) {
                weight = (i + 1) * (i + 1);
            }

            total += scores[i] * weight;
            totalWeight += weight;
        }

        return total / totalWeight;
    }
}
