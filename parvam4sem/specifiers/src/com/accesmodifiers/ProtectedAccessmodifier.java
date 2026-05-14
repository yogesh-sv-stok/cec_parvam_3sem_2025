package com.accesmodifiers;

import java.util.Random;
import java.util.Scanner;

public class ProtectedAccessmodifier {

    // Method to display ASCII art
    public static void showChoice(int choice) {

        switch (choice) {

            case 1: // ROCK
                System.out.println("╔════════════════════════════════════╗");
                System.out.println("║              ROCK 🪨              ║");
                System.out.println("╚════════════════════════════════════╝");
                System.out.println("            _______                 ");
                System.out.println("        ---'   ____)                ");
                System.out.println("              (_____)               ");
                System.out.println("              (_____)               ");
                System.out.println("              (____)                ");
                System.out.println("        ---.__(___)                 ");
                break;

            case 2: // PAPER
                System.out.println("╔════════════════════════════════════╗");
                System.out.println("║             PAPER 📄              ║");
                System.out.println("╚════════════════════════════════════╝");
                System.out.println("             _______                ");
                System.out.println("         ---'   ____)____           ");
                System.out.println("                   ______)          ");
                System.out.println("                  _______)          ");
                System.out.println("                 _______)           ");
                System.out.println("         ---.__________)            ");
                break;

            case 3: // SCISSORS
                System.out.println("╔════════════════════════════════════╗");
                System.out.println("║           SCISSORS ✂️             ║");
                System.out.println("╚════════════════════════════════════╝");
                System.out.println("             _______                ");
                System.out.println("         ---'   ____)____           ");
                System.out.println("                   ______)          ");
                System.out.println("                __________)         ");
                System.out.println("               (____)               ");
                System.out.println("         ---.__(___)                ");
                break;
        }

        System.out.println("\n══════════════════════════════════════\n");
    }

    // Method to return choice name
    public static String getChoice(int choice) {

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

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        boolean playAgain = true;

        System.out.println("=====================================");
        System.out.println("      ROCK PAPER SCISSORS GAME       ");
        System.out.println("         USER vs COMPUTER            ");
        System.out.println("=====================================");

        while (playAgain) {

            System.out.println("\nChoose your option:");
            System.out.println("1. ROCK");
            System.out.println("2. PAPER");
            System.out.println("3. SCISSORS");

            int userInput = sc.nextInt();

            // Validate input
            if (userInput < 1 || userInput > 3) {
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
                continue;
            }

            // Computer choice
            int computerChoice = random.nextInt(3) + 1;

            // Display choices
            System.out.println("\nYOUR CHOICE:");
            showChoice(userInput);

            System.out.println("COMPUTER CHOICE:");
            showChoice(computerChoice);

            // Result logic
            if (userInput == computerChoice) {
                System.out.println("🤝 Match Draw!");
            } else if ((userInput == 1 && computerChoice == 3) ||
                       (userInput == 2 && computerChoice == 1) ||
                       (userInput == 3 && computerChoice == 2)) {

                System.out.println("🎉 You Win!");
            } else {
                System.out.println("💻 Computer Wins!");
            }

            // Play again option
            System.out.println("\nDo you want to play again? (yes/no)");
            String answer = sc.next();

            if (!answer.equalsIgnoreCase("yes")) {
                playAgain = false;
            }
        }

        System.out.println("\nThanks for playing Rock Paper Scissors! 🎮");

        sc.close();
    }
}