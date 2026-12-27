
package week3.workshop;

public class ShootingCompetitor extends Competitor {

    public void practiseShooting() {
        System.out.println("Shooting competitor is practising shooting.");
    }

    @Override
    public String getFullDetails() {
        return "SHOOTING: " + super.getFullDetails();
    }
}
