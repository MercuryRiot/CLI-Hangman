# Hangman Game

A console-based Hangman word guessing game in Java.

## Build and Run

```bash
mvn clean package
java -jar target/hangman.jar
```

## Gameplay

- Guess letters to reveal a hidden word
- 7 attempts to complete the word
- Correct guesses reveal matching letters
- Wrong guesses reduce your attempts
- Face off against 30+ programming-related words

## Files

- `Game.java` - Core game logic and word management
- `GameState.java` - Game state enum (PLAYING, WON, LOST)
- `HangmanGame.java` - Command-line interface and game loop
