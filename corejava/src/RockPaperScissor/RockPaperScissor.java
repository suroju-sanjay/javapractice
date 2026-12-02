package RockPaperScissor;

import java.util.Scanner;
import java.util.Random;

public class RockPaperScissor {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random random = new Random();

		int playerScore = 0;
		int computerScore = 0;
		int draws = 0;

		int round = 1;
		int maxRounds = 5;

		while (round <= maxRounds) {

			System.out.println("\n========== ROUND " + round + " ==========");

			System.out.println("1. Rock");
			System.out.println("2. Paper");
			System.out.println("3. Scissors");
			System.out.println("0. Exit");

			System.out.print("Enter your choice: ");

			int player = sc.nextInt();

			if (player == 0) {
				System.out.println("You exited the game!");
				break;
			}

			if (player < 1 || player > 3) {
				System.out.println("Invalid choice! Try again.");
				continue;
			}

			// Computer generates random choice
			int computer = random.nextInt(3) + 1;

			System.out.println("\nYour choice: " + getChoice(player));
			System.out.println("Computer choice: " + getChoice(computer));

			// Winner calculation
			if (player == computer) {

				System.out.println("MATCH DRAW!");
				draws++;

			} else if ((player == 1 && computer == 3) || (player == 2 && computer == 1)
					|| (player == 3 && computer == 2)) {

				System.out.println("YOU WIN!");
				playerScore++;

			} else {

				System.out.println("COMPUTER WINS!");
				computerScore++;
			}

//             Scoreboard
			System.out.println("\n========== SCORE BOARD ==========");
			System.out.println("Your Score: " + playerScore);
			System.out.println("Computer Score: " + computerScore);
			System.out.println("Draws: " + draws);

			round++;
		}

		// Final result
		System.out.println("\n========== FINAL RESULT ==========");

		System.out.println("Your Score: " + playerScore);
		System.out.println("Computer Score: " + computerScore);
		System.out.println("Draws: " + draws);

		if (playerScore > computerScore) {

			System.out.println("\nYOU ARE THE CHAMPION!");

		} else if (playerScore < computerScore) {

			System.out.println("\nCOMPUTER IS THE CHAMPION!");

		} else {

			System.out.println("\nOVERALL MATCH DRAW!");
		}

		System.out.println("\nTHANK YOU FOR PLAYING!");

		sc.close();
	}

	static String getChoice(int choice) {

		switch (choice) {

		case 1:
			return "Rock";

		case 2:
			return "Paper";

		case 3:
			return "Scissors";

		default:
			return "Invalid";
		}
	}
}
