import java.util.Scanner;
import java.util.Random;

public class WheelOfFortune {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] words = {"JAVA", "ARRAY", "METHOD", "STRING", "SCANNER", "KEYBOARD"};
        String word = words[rand.nextInt(words.length)];

        boolean[] opened = new boolean[word.length()];
        boolean[] used = new boolean[26];
        int attempts = 6;
        int score = 0;
        int left = word.length();

        System.out.println("WHEEL OF FORTUNE");
        System.out.println("Guess the word, enter one uppercase letter each turn");
        System.out.println("10 points for each opened letter, 6 wrong attempts");

        while (left > 0 && attempts > 0) {
            System.out.println();
            System.out.print("Word: ");
            for (int i = 0; i < word.length(); i++) {
                if (opened[i] == true) {
                    System.out.print(word.charAt(i) + " ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
            System.out.println("Score: " + score);
            System.out.println("Attempts left: " + attempts);
            System.out.print("Guess: ");
            String input = sc.nextLine().trim();

            if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'Z') {
                System.out.println("Wrong input, enter one uppercase letter A-Z");
            } else {
                char letter = input.charAt(0);
                if (used[letter - 'A'] == true) {
                    System.out.println("You already used this letter");
                } else {
                    used[letter - 'A'] = true;
                    int found = 0;
                    for (int i = 0; i < word.length(); i++) {
                        if (word.charAt(i) == letter) {
                            opened[i] = true;
                            found++;
                        }
                    }
                    if (found > 0) {
                        score = score + found * 10;
                        left = left - found;
                        System.out.println("Yes! Letters opened: " + found);
                    } else {
                        attempts--;
                        System.out.println("No such letter");
                    }
                }
            }
        }

        System.out.println();
        if (left == 0) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose!");
        }
        System.out.println("The word was: " + word);
        System.out.println("Your score: " + score);
    }
}