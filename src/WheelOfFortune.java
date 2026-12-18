import java.util.Scanner;

public class WheelOfFortune {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] words = {"JAVA", "COMPUTER", "KEYBOARD", "PROGRAM", "ARRAY", "LOOP"};
        String word = words[(int) (Math.random() * words.length)];

        boolean[] open = new boolean[word.length()];
        String used = "";
        int attempts = 6;
        int score = 0;

        while (attempts > 0) {
            // print word
            for (int i = 0; i < word.length(); i++) {
                if (open[i]) {
                    System.out.print(word.charAt(i) + " ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
            System.out.println("Score: " + score + "  Attempts: " + attempts);

            // check if all letters are open
            boolean win = true;
            for (int i = 0; i < open.length; i++) {
                if (!open[i]) {
                    win = false;
                }
            }
            if (win) {
                break;
            }

            System.out.print("Guess: ");
            String s = sc.nextLine();

            if (s.length() != 1 || s.charAt(0) < 'A' || s.charAt(0) > 'Z') {
                System.out.println("Wrong input, enter one letter A-Z");
                continue;
            }
            char c = s.charAt(0);

            if (used.indexOf(c) != -1) {
                System.out.println("You already used this letter");
                continue;
            }
            used = used + c;

            int count = 0;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == c) {
                    open[i] = true;
                    count++;
                }
            }

            if (count > 0) {
                score = score + count * 10;
                System.out.println("Yes! +" + (count * 10));
            } else {
                attempts--;
                System.out.println("No such letter");
            }
        }

        if (attempts > 0) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose!");
        }
        System.out.println("Word: " + word);
        System.out.println("Score: " + score);
    }
