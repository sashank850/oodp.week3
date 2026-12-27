
package week3.workshop;

public class ArcheryCompetitor extends Competitor {

    public void practiceArchery() {
        System.out.println("Archery competitor is practising archery.");
    }

    @Override
    public String getFullDetails() {
        return "ARCHERY: " + super.getFullDetails();
    }
}
