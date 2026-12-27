
package week3.workshop;

public class Competitor {

    private int competitorID;
    private Name name;
    private String country;
    private int[] scores = new int[0];

    // Set competitor ID
    public void setCompetitorID(int competitorID) {
        this.competitorID = competitorID;
    }

    public int getCompetitorID() {
        return competitorID;
    }

    // Set and get name
    public void setName(Name name) {
        this.name = name;
    }

    public Name getName() {
        return name;
    }

    // Set and get country
    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountry() {
        return country;
    }

    // Set and get scores
    public void setScores(int[] scores) {
        if (scores != null) {
            this.scores = scores.clone();
        }
    }

    public int[] getScores() {
        return scores.clone();
    }

    // Calculate overall score
    public double getOverallScore() {
        if (scores.length == 0) {
            return 0;
        }

        int total = 0;

        for (int score : scores) {
            total += score;
        }

        return (double) total / scores.length;
    }

    // Display full competitor details
    public String getFullDetails() {
        return "Competitor ID: " + competitorID
                + ", Name: " + name
                + ", Country: " + country
                + ", Overall Score: " + getOverallScore();
    }
}
