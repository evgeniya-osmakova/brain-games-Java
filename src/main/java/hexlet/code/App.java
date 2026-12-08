package hexlet.code;

import hexlet.code.games.Calc;
import hexlet.code.games.EvenOrNot;

import java.util.Scanner;

public class App {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("0 - Exit");

        String answer = scanner.next().toLowerCase().trim();

        System.out.println("Your choice: " + answer);

        switch (answer) {
            case "1":
                Cli.greeting();
                break;
            case "2":
                GameRunner.runGame(new EvenOrNot());
                break;
            case "3":
                GameRunner.runGame(new Calc());
                break;
            default:
                break;
        }
    }
}
