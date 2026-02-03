import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("🎮 Welcome to Rock Paper Scissors Game");
        System.out.println("Enter your choice:");
        System.out.println("1 - Rock");
        System.out.println("2 - Paper");
        System.out.println("3 - Scissors");

        int userChoice = sc.nextInt();
        int computerChoice = rand.nextInt(3) + 1; // 1 to 3

        // Display choices
        System.out.println("\nYour choice: " + getChoiceName(userChoice));
        System.out.println("Computer choice: " + getChoiceName(computerChoice));

        // Game logic
        if (userChoice == computerChoice) {
            System.out.println("🤝 It's a Draw!");
        }
        else if (
            (userChoice == 1 && computerChoice == 3) ||
            (userChoice == 2 && computerChoice == 1) ||
            (userChoice == 3 && computerChoice == 2)
        ) {
            System.out.println("🎉 You Win!");
        }
        else {
            System.out.println("😢 Computer Wins!");
        }

        sc.close();
    }

    // Method to convert number to choice name
    static String getChoiceName(int choice) {
        if (choice == 1)
            return "Rock";
        else if (choice == 2)
            return "Paper";
        else
            return "Scissors";
    }
}