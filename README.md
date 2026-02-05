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

<<<<<<< HEAD
- `Game.java` - Core game logic and word management
- `GameState.java` - Game state enum (PLAYING, WON, LOST)
- `HangmanGame.java` - Command-line interface and game loop
=======
### Using the Executable JAR

```bash
java -jar target/hangman.jar
```

### Using Maven

```bash
mvn exec:java -Dexec.mainClass="com.hangman.HangmanGame"
```

## How to Play

1. Run the game using the command above
2. The game will select a random word and display it as underscores
3. Enter a letter (A-Z) when prompted
4. The game will reveal if the letter is in the word
5. You have 6 attempts to guess the word
6. Win by guessing all letters, or lose if attempts run out
7. Choose to play again or exit


## POM Configuration

The `pom.xml` includes:
- **Java Compiler**: Java 11 target
- **Maven JAR Plugin**: Creates the base JAR with manifest
- **Maven Shade Plugin**: Packages all dependencies into a fat JAR
- **JUnit**: For testing (optional)

## Building an Uber JAR

The Shade Plugin is configured to create a "fat JAR" that includes all dependencies, making it standalone and runnable without any classpath configuration.

## File Descriptions

### GameState.java
Enum representing the three possible game states:
- `PLAYING`: Game is in progress
- `WON`: Player successfully guessed the word
- `LOST`: Player ran out of attempts

### Game.java
Core game logic including:
- Word management and random selection
- Letter guessing mechanism
- Display state tracking
- Game state management
- Win/loss condition checking

### HangmanGame.java
Game UI and flow control:
- Welcome and goodbye messages
- Game loop management
- User input handling
- Status display
- Formatted output with ASCII boxes

## Notes

- The game is case-insensitive
- The word list is hardcoded; can be modified in `Game.java`
- Console output uses Unicode box-drawing characters (may not display correctly on all terminals)
>>>>>>> fcf024a6ecaae2a55d8324f5da95c873dd266266
