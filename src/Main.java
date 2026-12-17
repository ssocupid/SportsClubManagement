public class Main {
    public static void main(String[] args) {

        // Create a sport
        Sport basketball = new Sport("Basketball", 5);

        // Create two athletes with example data
        Athlete athlete1 = new Athlete("Ruslan", 18, 175.0);
        Athlete athlete2 = new Athlete("Arman", 19, 182.0);

        // Create a club and connect it to the sport
        SportsClub club = new SportsClub(
                "Astana Hoops", "Astana", basketball
        );

        // Display information
        System.out.println("=== SPORT ===");
        basketball.displayInfo();

        System.out.println("\n=== SPORTS CLUB ===");
        club.displayInfo();

        System.out.println("\n=== ATHLETES ===");
        athlete1.displayInfo();
        System.out.println();
        athlete2.displayInfo();

        // Change an attribute using a setter
        System.out.println("\n=== UPDATE ===");
        athlete1.setAge(19);
        System.out.println(
                athlete1.getName() + "'s updated age: "
                        + athlete1.getAge()
        );

        // Compare two athletes by height
        System.out.println("\n=== COMPARISON ===");

        if (athlete1.getHeight() > athlete2.getHeight()) {
            System.out.println(
                    athlete1.getName() + " is taller than "
                            + athlete2.getName()
            );
        } else if (athlete1.getHeight() < athlete2.getHeight()) {
            System.out.println(
                    athlete2.getName() + " is taller than "
                            + athlete1.getName()
            );
        } else {
            System.out.println("The athletes have the same height.");
        }
    }
}