package hexlet.code;

import hexlet.code.games.Game;

import java.util.Scanner;

public class GameRunner {
    public static void runGame(Game game) {
        var name = Cli.greeting();

        Scanner scanner = new Scanner(System.in);
        System.out.println(game.getTask());

        var counter = 0;

        while (counter < 3) {
            game.play();
            System.out.println("Question: " + game.getCurrentQuestion());
            String answer = scanner.nextLine().toLowerCase().trim();

            if (answer.equals(game.getCorrectAnswer())) {
                System.out.println("Correct!");
            } else {
                System.out.println("'" + answer + "' is the wrong answer ;(. The correct answer was '" + game.getCorrectAnswer() + "'.");
                System.out.println("Let's try again, " + name + "!");
                return;
            }

            counter++;
        }

        System.out.println("Congratulations, " + name + "!");
    }
}
