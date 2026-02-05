package com.hangman;

import java.util.Scanner;

/**
 * Main class for the Hangman game UI and game flow
 */
public class HangmanGame {
    private Game game;
    private Scanner scanner;

    /**
     * Constructor for HangmanGame
     */
    public HangmanGame() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Main method to start the game
     */
    public static void main(String[] args) {
        HangmanGame hangman = new HangmanGame();
        hangman.run();
    }

    /**
     * Run the game loop
     */
    public void run() {
        displayWelcome();
        
        boolean playAgain = true;
        while (playAgain) {
            game = new Game();
            playGame();
            playAgain = askPlayAgain();
        }
        
        displayGoodbye();
        scanner.close();
    }

    /**
     * Main game loop
     */
    private void playGame() {
        while (game.getGameState() == GameState.PLAYING) {
            displayGameStatus();
            char guess = getPlayerGuess();
            
            boolean correct = game.guessLetter(guess);
            game.checkGameOver();
            
            if (correct) {
                System.out.println("Good guess!");
            } else {
                System.out.println("Wrong guess!");
            }
            System.out.println();
        }
        
        displayGameResult();
    }

    /**
     * Display the current game status
     */
    private void displayGameStatus() {
        System.out.println("Word: " + game.getDisplayWord());
        System.out.println("Attempts: " + game.getRemainingAttempts() + "/" + game.getMaxAttempts());
        System.out.println("Guessed: " + getGuessedLettersString());
        System.out.println();
    }

    /**
     * Get the guessed letters as a string
     */
    private String getGuessedLettersString() {
        if (game.getGuessedLetters().isEmpty()) {
            return "None";
        }
        StringBuilder sb = new StringBuilder();
        for (char c : game.getGuessedLetters()) {
            sb.append(c).append(" ");
        }
        return sb.toString().trim();
    }

    /**
     * Pad a string to the right
     */
    private String padRight(String s, int n) {
        return String.format("%-" + n + "s", s);
    }

    /**
     * Get a guess from the player
     */
    private char getPlayerGuess() {
        char guess;
        while (true) {
            System.out.print("Enter a letter: ");
            String input = scanner.nextLine().trim().toUpperCase();
            
            if (input.length() != 1) {
                System.out.println("Please enter a single letter.");
                continue;
            }
            
            guess = input.charAt(0);
            
            if (!Character.isLetter(guess)) {
                System.out.println("Please enter a valid letter (A-Z).");
                continue;
            }
            
            if (game.isLetterGuessed(guess)) {
                System.out.println("You already guessed '" + guess + "'. Try a different letter.");
                continue;
            }
            
            break;
        }
        return guess;
    }

    /**
     * Display the game result
     */
    private void displayGameResult() {
        System.out.println();
        if (game.getGameState() == GameState.WON) {
            System.out.println("YOU WON!");
            System.out.println("Word: " + game.getSecretWord());
        } else {
            System.out.println("GAME OVER");
            System.out.println("Word: " + game.getSecretWord());
        }
        System.out.println();
    }

    /**
     * Ask if player wants to play again
     */
    private boolean askPlayAgain() {
        while (true) {
            System.out.print("Play again (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("yes") || response.equals("y")) {
                System.out.println();
                return true;
            } else if (response.equals("no") || response.equals("n")) {
                return false;
            } else {
                System.out.println("Please enter 'yes' or 'no'.");
            }
        }
    }

    /**
     * Display welcome message
     */
    private void displayWelcome() {
        System.out.println();
        System.out.println("Welcome to HANGMAN!");
        System.out.println();
        System.out.println("Guess the word by suggesting letters.");
        System.out.println("You have 6 attempts to guess the word.");
        System.out.println("Let's begin!");
        System.out.println();
    }

    /**
     * Display goodbye message
     */
    private void displayGoodbye() {
        System.out.println("Thanks for playing!");
    }
}
