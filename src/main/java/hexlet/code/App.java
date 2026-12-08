package hexlet.code;

import java.util.Scanner;

public class App {
    private static void runGame(Game game) {
        var name = Cli.greeting();
        game.play();
        if (game.getSuccess()) {
            System.out.println("Congratulations, " + name + "!");
        } else {
            System.out.println("'" + game.getWrongAnswer() + "' is the wrong answer ;(. The correct answer was '" + game.getCorrectAnswer() + "'.");
            System.out.println("Let's try again, " + name + "!");
        }
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("0 - Exit");

        String answer = scanner.next().toLowerCase().trim();

        System.out.println("Your choice: " + answer);

        switch (answer) {
            case "1":
                Cli.greeting();
                break;
            case "2":
                runGame(new EvenOrNot());
                break;
            default:
                break;
        }
    }
}
