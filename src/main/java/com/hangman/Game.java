package com.hangman;

import java.util.*;

/**
 * Game class containing the core logic for the Hangman game
 */
public class Game {
    private static final String[] WORD_LIST = {
        "JAVA", "PYTHON", "HANGMAN", "PROGRAMMING", "COMPUTER",
        "ALGORITHM", "DATABASE", "FRAMEWORK", "ARCHITECTURE", "DEVELOPMENT",
        "DEBUGGING", "COMPILER", "VARIABLE", "FUNCTION", "INHERITANCE",
        "POLYMORPHISM", "ABSTRACTION", "INTERFACE", "PACKAGE", "EXCEPTION",
        "THREAD", "PROCESS", "MEMORY", "SOCKET", "PROTOCOL",
        "NETWORK", "SECURITY", "ENCRYPTION", "AUTHENTICATION", "AUTHORIZATION"
    };

    private String secretWord;
    private StringBuilder displayWord;
    private Set<Character> guessedLetters;
    private Set<Character> correctLetters;
    private int maxAttempts;
    private int remainingAttempts;
    private GameState gameState;

    /**
     * Constructor initializing the game
     */
    public Game() {
        this.secretWord = getRandomWord();
        this.displayWord = initializeDisplay();
        this.guessedLetters = new HashSet<>();
        this.correctLetters = new HashSet<>();
        this.maxAttempts = 7;
        this.remainingAttempts = maxAttempts;
        this.gameState = GameState.PLAYING;
    }

    /**
     * Get a random word from the word list
     */
    private String getRandomWord() {
        Random random = new Random();
        return WORD_LIST[random.nextInt(WORD_LIST.length)];
    }

    /**
     * Initialize the display with underscores
     */
    private StringBuilder initializeDisplay() {
        StringBuilder display = new StringBuilder();
        for (int i = 0; i < secretWord.length(); i++) {
            display.append("_ ");
        }
        return display;
    }

    /**
     * Make a guess with a letter
     */
    public boolean guessLetter(char letter) {
        letter = Character.toUpperCase(letter);

        if (guessedLetters.contains(letter)) {
            return false; // Letter already guessed
        }

        guessedLetters.add(letter);

        if (secretWord.contains(String.valueOf(letter))) {
            correctLetters.add(letter);
            updateDisplay();
            return true;
        } else {
            remainingAttempts--;
            return false;
        }
    }

    /**
     * Update the display word with correctly guessed letters
     */
    private void updateDisplay() {
        StringBuilder newDisplay = new StringBuilder();
        for (int i = 0; i < secretWord.length(); i++) {
            char c = secretWord.charAt(i);
            if (correctLetters.contains(c)) {
                newDisplay.append(c).append(" ");
            } else {
                newDisplay.append("_ ");
            }
        }
        displayWord = newDisplay;
        
        // Check if word is complete
        if (!displayWord.toString().contains("_")) {
            gameState = GameState.WON;
        }
    }

    /**
     * Check if game is over
     */
    public void checkGameOver() {
        if (remainingAttempts <= 0) {
            gameState = GameState.LOST;
        }
    }

    // Getters
    public String getDisplayWord() {
        return displayWord.toString().trim();
    }

    public String getSecretWord() {
        return secretWord;
    }

    public Set<Character> getGuessedLetters() {
        return new HashSet<>(guessedLetters);
    }

    public int getRemainingAttempts() {
        return remainingAttempts;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public GameState getGameState() {
        return gameState;
    }

    public boolean isLetterGuessed(char letter) {
        return guessedLetters.contains(Character.toUpperCase(letter));
    }

    public boolean isLetterCorrect(char letter) {
        return correctLetters.contains(Character.toUpperCase(letter));
    }
}
