import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String[] players = new String[10];

    static String[][] details = new String[10][2];

    static int count = 0;

    static int calculateFee(int sport) {

        switch (sport) {
            case 1:
                return 500;

            case 2:
                return 400;

            default:
                return 0;
        }
    }

    static void validateName(String name) throws Exception {

        if (name.trim().isEmpty()) {
            throw new Exception("Name cannot be empty!");
        }
    }

    public static void main(String[] args) {

        try {

            int choice;

            do {

                System.out.println("\n===== SPORTS CLUB =====");
                System.out.println("1. Register Player");
                System.out.println("2. View Players");
                System.out.println("3. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        if (count < 10) {

                            System.out.print("Enter Player Name: ");
                            String name = sc.nextLine();

                            validateName(name);

                            System.out.println("1. Cricket - Rs.500");
                            System.out.println("2. Football - Rs.400");

                            System.out.print("Select Sport: ");
                            int sport = sc.nextInt();

                            int fee = calculateFee(sport);

                            if (fee > 0) {

                                players[count] = name;

                                details[count][0] = name;
                                details[count][1] =
                                        sport == 1 ? "Cricket" : "Football";

                                Sports player;

                                if (sport == 1) {
                                    player = new Cricket(name);
                                } else {
                                    player = new Football(name);
                                }

                                count++;

                                System.out.println("\nRegistration Successful!");
                                player.displayDetails();
                                System.out.println("Membership Fee: Rs." + fee);

                            } else {

                                System.out.println("Invalid Sport!");
                            }

                        } else {

                            System.out.println("Registration Full!");
                        }

                        break;

                    case 2:

                        if (count == 0) {

                            System.out.println("No Players Found!");

                        } else {

                            int i = 0;

                            while (i < count) {

                                System.out.println("\nPlayer: " + players[i]);
                                System.out.println("Sport: " + details[i][1]);

                                i++;
                            }

                            for (int j = 0; j < count; j++) {
                                System.out.println("Player " + (j + 1)
                                        + ": " + players[j]);
                            }
                        }

                        break;

                    case 3:

                        System.out.println("Thank You!");

                        break;

                    default:

                        System.out.println("Invalid Choice!");
                }

            } while (choice != 3);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            sc.close();
            System.out.println("Program Closed.");
        }
    }
}