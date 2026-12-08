package hexlet.code;

import java.util.Scanner;

public class EvenOrNot implements Game {
    public boolean isSuccess;
    public String wrongAnswer;
    public String correctAnswer;

    public void play() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Answer 'yes' if the number is even, otherwise answer 'no'.");

        var counter = 0;

        while (counter < 3) {
            var number = (int) (Math.random() * 100);

            System.out.println("Question: " + number);
            String answer = scanner.next().toLowerCase().trim();

            var isEven = number % 2 == 0;

            var YES = "yes";
            var NO = "no";

            if ((isEven && answer.equals(YES)) || (!isEven && answer.equals(NO))) {
                System.out.println("Correct!");
            } else {
                isSuccess = false;
                wrongAnswer = answer;
                correctAnswer = isEven ? YES : NO;
                return;
            }

            counter++;
        }

        isSuccess = true;
    }

    public String getWrongAnswer() {
        return wrongAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public boolean getSuccess() {
        return isSuccess;
    }
}
