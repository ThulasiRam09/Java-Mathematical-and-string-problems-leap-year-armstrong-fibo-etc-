import java.util.*;

public class BaseBall {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String playAgain;

        do {
            playGame(); // call the method that runs the main game loop
            System.out.print("Do you like to play Again(yes/no): ");
            playAgain = scanner.next().toLowerCase();
        } while (playAgain.equals("yes"));

        System.out.println("Thanks for Playing!🥳🎉");
        scanner.close();
    }

    public static void playGame() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int score = 0;

        System.out.println("⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾");
        System.out.println("Welcome to Baseball Game");
        System.out.println("⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾⚾");

        while (true) {
            System.out.print("CHOOSE A NUMBER FROM 1 to 10: ");
            int player = scanner.nextInt();
            int computer = random.nextInt(10) + 1;

            System.out.println("Computer's Number: " + computer);

            if (player == computer) {
                System.out.println("You are Out.😲");
                break;
            } else {
                score += player;
                System.out.println("Your score is: " + score);
            }
        }

        System.out.println("Final score is: " + score);
        scanner.close();
        }
}

