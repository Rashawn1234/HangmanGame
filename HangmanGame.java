
import java.util.Scanner;
import java.util.Random;

public class HangmanGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // Possible words
        String[] words = {"JAVA", "COMPUTER", "SECURITY", "CODING", "KEYBOARD"};

        // Select a random word
        String secretWord = words[random.nextInt(words.length)];

        // Variables
        int incorrectGuesses = 0;
        int maxAttempts = 6;
        String guessedLetters = "";
        boolean won = false;

        System.out.println("WELCOME TO HANGMAN!");
        System.out.println("--------------------");

        // Continue playing until the player wins or loses
        while (incorrectGuesses < maxAttempts && !won) {

            // Display hidden word
            System.out.print("\nWord: ");

            for (int i = 0; i < secretWord.length(); i++) {

                char letter = secretWord.charAt(i);

                if (guessedLetters.contains(String.valueOf(letter))) {
                    System.out.print(letter + " ");
                } else {
                    System.out.print("_ ");
                }
            }

            // Display game information
            System.out.println("\nIncorrect Guesses: " + incorrectGuesses);
            System.out.println("Remaining Attempts: " +
                    (maxAttempts - incorrectGuesses));

            System.out.println("Guessed Letters: " + guessedLetters);

            // Ask player for a letter
            System.out.print("\nEnter a letter: ");
            String guess = input.next().toUpperCase();

            // Check if input is one letter
            if (guess.length() != 1) {
                System.out.println("Enter only one letter!");
                continue;
            }

            char guessedLetter = guess.charAt(0);

            // Check if letter was already guessed
            if (guessedLetters.contains(guess)) {
                System.out.println("You already guessed that letter!");
                continue;
            }

            // Save guessed letter
            guessedLetters += guessedLetter;

            // Check if guess is correct
            if (secretWord.contains(guess)) {
                System.out.println("Correct guess!");
            } else {
                System.out.println("Wrong guess!");
                incorrectGuesses++;
            }

            // Check if the player won
            won = true;

            for (int i = 0; i < secretWord.length(); i++) {
                if (!guessedLetters.contains(
                        String.valueOf(secretWord.charAt(i)))) {
                    won = false;
                    break;
                }
            }

            // Display progress using Math
            double progress = (double) guessedLetters.length()
                    / secretWord.length() * 100;

            System.out.printf("Guess progress: %.2f%%\n", progress);
        }

        // Final result
        System.out.println("\n--------------------");

        if (won) {
            System.out.println("CONGRATULATIONS! YOU WON!");
            System.out.println("Secret word: " + secretWord);
        } else {
            System.out.println("GAME OVER!");
            System.out.println("The word was: " + secretWord);
        }

        System.out.println("--------------------");

        input.close();
    }
}

