
package week3.workshop;

public class Main {

    public static void main(String[] args) {

        // QUESTION 1: CREATE AND TEST COMPETITOR
        System.out.println("===== QUESTION 1 =====");

        int[] scores = {60, 70, 80};

        ShashankCompetitor c1 = new ShashankCompetitor(101);

        c1.setName(new Name("Shashank", "Neupane"));
        c1.setLevel("Beginner");
        c1.setCountry("Nepal");
        c1.setScores(scores);

        System.out.println("Competitor ID: " + c1.getCompetitorID());
        System.out.println("Name: " + c1.getName());
        System.out.println("Level: " + c1.getLevel());
        System.out.println("Country: " + c1.getCountry());
        System.out.println("Overall Score: " + c1.getOverallScore());


        // QUESTION 2: VALIDATION
        System.out.println("\n===== QUESTION 2 =====");

        ShashankCompetitor invalidCompetitor =
                new ShashankCompetitor(-5);

        c1.setLevel("Expert");

        System.out.println("Invalid ID test result: "
                + invalidCompetitor.getCompetitorID());

        System.out.println("Current valid level: " + c1.getLevel());


        // QUESTION 3: IMMUTABLE NAME
        System.out.println("\n===== QUESTION 3 =====");

        Name personName = new Name("Shashank", "Neupane");

        System.out.println("First Name: " + personName.getFirstName());
        System.out.println("Last Name: " + personName.getLastName());
        System.out.println("Full Name: " + personName);

        // Name has no setters, so its values cannot be changed.


        // QUESTION 4 AND 5: POLYMORPHISM
        System.out.println("\n===== QUESTION 4 & 5 =====");

        ShashankCompetitor c = new AdvancedCompetitor(102);

        c.setName(new Name("Shashank", "Neupane"));
        c.setCountry("Nepal");
        c.setLevel("Advanced");
        c.setScores(scores);

        System.out.println("Competitor ID: " + c.getCompetitorID());
        System.out.println("Name: " + c.getName());
        System.out.println("Level: " + c.getLevel());
        System.out.println("Country: " + c.getCountry());

        System.out.println("\nRuntime Polymorphism:");
        System.out.println("Overall Score: " + c.getOverallScore());

        System.out.println("\nAverage Score: "
                + c.getOverallScore(scores));

        System.out.println("Weighted Average: "
                + c.getOverallScore(scores, "Advanced"));


        // QUESTION 6: FINAL VARIABLE
        System.out.println("\n===== QUESTION 6 =====");

        System.out.println("Competitor ID: " + c.getCompetitorID());
        System.out.println("competitorID is final and cannot be changed.");

        // Uncomment the following line to see the compilation error:
        // c.setCompetitorID(999);

        // There is no setCompetitorID() method because the ID is final.


        // QUESTION 7: FINAL METHOD
        System.out.println("\n===== QUESTION 7 =====");

        SpecialCompetitionRules rules =
                new SpecialCompetitionRules();

        rules.displayRules();

        // displayRules() cannot be overridden because it is final.


        // QUESTION 8: UPCASTING
        System.out.println("\n===== QUESTION 8 =====");

        AdvancedCompetitor advanced = new AdvancedCompetitor(103);

        advanced.setName(new Name("Shashank", "Neupane"));
        advanced.setLevel("Advanced");
        advanced.setCountry("Nepal");
        advanced.setScores(scores);

        ShashankCompetitor c8 = advanced;

        System.out.println("Competitor ID: " + c8.getCompetitorID());
        System.out.println("Competitor Name: " + c8.getName());
        System.out.println("Competitor Level: " + c8.getLevel());
        System.out.println("Competitor Country: " + c8.getCountry());
        System.out.println("Overall Score: " + c8.getOverallScore());

        // c8 can access parent methods, but not child-only methods
        // directly through the parent reference.


        // QUESTION 9: UPCASTING WITH ARCHERY COMPETITOR
        System.out.println("\n===== QUESTION 9 =====");

        ArcheryCompetitor archer = new ArcheryCompetitor();

        archer.setCompetitorID(201);
        archer.setName(new Name("Shashank", "Neupane"));
        archer.setCountry("Nepal");
        archer.setScores(new int[]{80, 90, 85});

        Competitor competitor = archer;

        System.out.println("Overall Score: "
                + competitor.getOverallScore());

        // This would cause a compilation error:
        // competitor.practiceArchery();


        // QUESTION 10: ARRAYLIST AND POLYMORPHISM
        System.out.println("\n===== QUESTION 10 =====");

        ArcheryCompetitor archer10 = new ArcheryCompetitor();
        EsportsCompetitor esports10 = new EsportsCompetitor();
        ShootingCompetitor shooter10 = new ShootingCompetitor();

        archer10.setCompetitorID(301);
        archer10.setName(new Name("Ram", "Sharma"));
        archer10.setCountry("Nepal");
        archer10.setScores(new int[]{80, 85, 90});

        esports10.setCompetitorID(302);
        esports10.setName(new Name("Hari", "Thapa"));
        esports10.setCountry("Nepal");
        esports10.setScores(new int[]{90, 95, 85});
        esports10.setGamePlayed("Valorant");

        shooter10.setCompetitorID(303);
        shooter10.setName(new Name("Sita", "Rai"));
        shooter10.setCountry("Nepal");
        shooter10.setScores(new int[]{75, 80, 85});

        Competitor comp1 = archer10;
        Competitor comp2 = esports10;
        Competitor comp3 = shooter10;

        java.util.ArrayList<Competitor> competitors =
                new java.util.ArrayList<>();

        competitors.add(comp1);
        competitors.add(comp2);
        competitors.add(comp3);

        for (Competitor competitor10 : competitors) {
            System.out.println(competitor10.getFullDetails());
        }


        // QUESTION 11: DOWNCASTING
        System.out.println("\n===== QUESTION 11 =====");

        ((AdvancedCompetitor) c).extraTraining();


        // QUESTION 12: INSTANCEOF AND SAFE DOWNCASTING
        System.out.println("\n===== QUESTION 12 =====");

        for (Competitor currentCompetitor : competitors) {

            if (currentCompetitor instanceof ArcheryCompetitor) {
                ArcheryCompetitor a =
                        (ArcheryCompetitor) currentCompetitor;

                a.practiceArchery();

            } else if (currentCompetitor instanceof EsportsCompetitor) {
                EsportsCompetitor e =
                        (EsportsCompetitor) currentCompetitor;

                e.playGame();

            } else if (currentCompetitor instanceof ShootingCompetitor) {
                ShootingCompetitor s =
                        (ShootingCompetitor) currentCompetitor;

                s.practiseShooting();
            }
        }


        // QUESTION 13: SAFE DOWNCASTING OF ESPORTS COMPETITOR
        System.out.println("\n===== QUESTION 13 =====");

        EsportsCompetitor esports13 = new EsportsCompetitor();

        esports13.setCompetitorID(401);
        esports13.setName(new Name("Shashank", "Neupane"));
        esports13.setCountry("Nepal");
        esports13.setGamePlayed("Valorant");

        // Upcasting
        Competitor competitor13 = esports13;

        // Safe downcasting using instanceof
        if (competitor13 instanceof EsportsCompetitor) {
            EsportsCompetitor esports =
                    (EsportsCompetitor) competitor13;

            System.out.println("Game Played: "
                    + esports.getGamePlayed());
        }


        // QUESTION 14: HANDLING CLASS CAST EXCEPTION
        System.out.println("\n===== QUESTION 14 =====");

        ArcheryCompetitor archer14 = new ArcheryCompetitor();

        archer14.setCompetitorID(501);
        archer14.setName(new Name("Shashank", "Neupane"));
        archer14.setCountry("Nepal");

        // Upcasting
        Competitor competitor14 = archer14;

        try {
            // Incorrect downcasting
            EsportsCompetitor esports14 =
                    (EsportsCompetitor) competitor14;

            esports14.playGame();

        } catch (ClassCastException e) {
            System.out.println("ClassCastException caught!");
            System.out.println(
                    "Cannot convert ArcheryCompetitor into EsportsCompetitor."
            );
        }

    }
}
