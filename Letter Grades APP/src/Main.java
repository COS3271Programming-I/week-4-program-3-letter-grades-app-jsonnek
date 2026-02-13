// Jonathan Sonnek
// February 12, 2026
// Letter Grades APP

import java.util.Scanner;

public class Main {
    static Scanner userinput = new Scanner(System.in);

    public static void main(String[] args) {
        int score;
//      Get score from user
        System.out.print("Enter your score (0-100): ");
        score = userinput.nextInt();
        userinput.nextLine(); // consume leftover newline

//      Anything that is worse than a D becomes an F
        int ascii = 74 - (score / 10);
        if (ascii > 68) {
            ascii = 70;
        }

        char letter = (char) ascii;
        int lastDigit = score % 10;
//      Build grade string (letter + + or -)
        String grade = "" + letter;

        if (letter == 'A') {
            // 93-100 A, 90-92 A-
            if (score < 93) {
                grade += "-";
            }
        }
        else if (letter != 'F') {
            // B/C/D get +, -, or nothing based on last digit
            if (lastDigit >= 7) {
                grade += "+";
            }
            else if (lastDigit <= 2) {
                grade += "-";
            }
        }
        System.out.println("Grade = " + grade);
    }
}