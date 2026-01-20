import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] rps = {"rock", "paper", "scissors"};
        String computerMove;
        String userMove;

        int userScore = 0;
        int computerScore = 0;

        System.out.println("Welcome to Rock, Paper, Scissors);
        System.out.println("Type 'quit' at any time to end the game.");

        while (true) {
            System.out.print("\nEnter your move (rock, paper, scissors): ");
            userMove = scanner.nextLine().toLowerCase();

            if (userMove.equals("quit")) {
                break;
            }

            if (!userMove.equals("rock") && !userMove.equals("paper") && !userMove.equals("scissors")) {
                System.out.println("Invalid move! Please type rock, paper, or scissors.");
                continue;
            }

            int randIndex = random.nextInt(3); // Generates 0, 1, or 2
            computerMove = rps[randIndex];

            System.out.println("Computer played: " + computerMove);

            if (userMove.equals(computerMove)) {
                System.out.println("It's a tie!");
            }
            else if (userMove.equals("rock")) {
                if (computerMove.equals("scissors")) {
                    System.out.println("You win! Rock crushes Scissors");
                    userScore++;
                } else {
                    System.out.println("You lose! Paper covers Rock.");
                    computerScore++;
                }
            }
            else if (userMove.equals("paper")) {
                if (computerMove.equals("rock")) {
                    System.out.println("You win! Paper covers Rock.");
                    userScore++;
                } else {
                    System.out.println("You lose! Scissors cuts Paper.");
                    computerScore++;
                }
            }
            else if (userMove.equals("scissors")) {
                if (computerMove.equals("paper")) {
                    System.out.println("You win! Scissors cuts Paper.");
                    userScore++;
                } else {
                    System.out.println("You lose! Rock crushes Scissors.");
                    computerScore++;
                }
            }

            System.out.println("Score -> You: " + userScore + " | Computer: " + computerScore);
        }

        System.out.println("\n--- Game Over ---");
        System.out.println("Final Score -> You: " + userScore + " | Computer: " + computerScore);
        scanner.close();
    }
}