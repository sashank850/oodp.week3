
package week3.workshop;

public class EsportsCompetitor extends Competitor {

    private String gamePlayed;

    public void setGamePlayed(String gamePlayed) {
        this.gamePlayed = gamePlayed;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }

    public void playGame() {
        System.out.println("Playing game: " + gamePlayed);
    }

    @Override
    public String getFullDetails() {
        return "ESPORTS: " + super.getFullDetails()
                + ", Game Played: " + gamePlayed;
    }
}
