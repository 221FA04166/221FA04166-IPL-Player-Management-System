
import com.ipl.management.controller.PlayerController;
import com.ipl.management.model.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nIPL Player Management System");
            System.out.println("1. Add Player");
            System.out.println("2. Update Player Stats");
            System.out.println("3. Display Player Details");
            System.out.println("4. Display Team Roster");
            System.out.println("5. Display Top Scorer");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter ID, Name, Team, Role, Runs, Wickets: ");
                    controller.addPlayer(new Player(scanner.nextInt(), scanner.next(), scanner.next(), 
                                                     scanner.next(), scanner.nextInt(), scanner.nextInt()));
                    break;
                case 2:
                    System.out.print("Enter Player ID, Runs, Wickets to update: ");
                    controller.updatePlayerStats(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());
                    break;
                case 3:
                    System.out.print("Enter Player ID: ");
                    controller.displayPlayerById(scanner.nextInt());
                    break;
                case 4:
                    System.out.print("Enter Team Name: ");
                    controller.displayTeamRoster(scanner.next());
                    break;
                case 5:
                    controller.displayTopScorer();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
