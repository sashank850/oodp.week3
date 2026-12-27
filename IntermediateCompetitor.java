
package week3.workshop;

public class IntermediateCompetitor extends ShashankCompetitor {

    @Override
    public double getOverallScore() {

        return getOverallScore(
            getScores(), "Intermediate"
        );
    }
}
