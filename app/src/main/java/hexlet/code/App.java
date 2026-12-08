package hexlet.code;

import hexlet.code.games.*;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("4 - GCD");
        System.out.println("5 - Progression");
        System.out.println("6 - Prime");
        System.out.println("0 - Exit");
        System.out.println("Your choice: ");
        String answer = scanner.nextLine().toLowerCase().trim();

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
            case "4":
                GameRunner.runGame(new GCD());
                break;
            case "5":
                GameRunner.runGame(new Progression());
                break;
            case "6":
                GameRunner.runGame(new PrimeOrNot());
                break;
            default:
                break;
        }

        scanner.close();
    }
}
