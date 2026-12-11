import java.util.Scanner;
import java.util.Random;
public class WheelOfFortune {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        String[] words = {
                "JAVA",
                "COMPUTER",
                "PROGRAM",
                "SCHOOL",
                "GAMING",
                "INTERNET"
        };

        String word = words[random.nextInt(words.length)];

        boolean[] revealed = new boolean[word.length()];

        boolean[] guessedLetters = new boolean[26];

        int score = 0;
        int attempts = 6;

        System.out.println("=== WHEEL OF FORTUNE ===");
        System.out.println("Guess the hidden word!");
        System.out.println("You have 6 wrong attempts.");

        while (attempts > 0 && !isWordRevealed(revealed)) {

            displayWord(word, revealed);

            System.out.println("Score: " + score);
            System.out.println("Remaining attempts: " + attempts);

            System.out.print("Guess a letter (A-Z): ");

            String guess = input.next();

            if (guess.length() != 1 ||
                    guess.charAt(0) < 'A' ||
                    guess.charAt(0) > 'Z') {

                System.out.println("Invalid input! Enter one uppercase letter.");
                continue;
            }

            char letter = guess.charAt(0);

            if (guessedLetters[letter - 'A']) {

                System.out.println("You already guessed this letter!");
                continue;
            }

            guessedLetters[letter - 'A'] = true;

            boolean found = false;

            for (int i = 0; i < word.length(); i++) {

                if (word.charAt(i) == letter && !revealed[i]) {

                    revealed[i] = true;
                    score += 10;
                    found = true;
                }
            }

            if (found) {

                System.out.println("Correct letter!");
                System.out.println("You earned points!");

            } else {

                attempts--;
                System.out.println("Wrong letter!");
            }
        }

        System.out.println("\n=== GAME OVER ===");

        displayWord(word, revealed);

        System.out.println("The word was: " + word);
        System.out.println("Final score: " + score);

        if (isWordRevealed(revealed)) {

            System.out.println("CONGRATULATIONS! YOU WON!");

        } else {

            System.out.println("YOU LOST! Better luck next time!");
        }

        input.close();
    }

    public static void displayWord(String word, boolean[] revealed) {

        System.out.print("Word: ");

        for (int i = 0; i < word.length(); i++) {

            if (revealed[i]) {

                System.out.print(word.charAt(i) + " ");

            } else {

                System.out.print("_ ");
            }
        }

        System.out.println();
    }

    public static boolean isWordRevealed(boolean[] revealed) {

        for (int i = 0; i < revealed.length; i++) {

            if (!revealed[i]) {

                return false;
            }
        }

        return true;
    }



}
