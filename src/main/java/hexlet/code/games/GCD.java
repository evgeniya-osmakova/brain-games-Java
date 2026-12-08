package hexlet.code.games;

public class GCD implements Game {
    private String correctAnswer;
    private String currentQuestion;

    public void play() {
        var number1 = (int) (Math.random() * 100);
        var number2 = (int) (Math.random() * 100);

        currentQuestion = number1 + " " + number2;

        while (number2 != 0) {
            var temp = number2;
            number2 = number1 % number2;
            number1 = temp;
        }

        correctAnswer = String.valueOf(number1);
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getTask() {
        return "Find the greatest common divisor of given numbers.";
    }

    public String getCurrentQuestion() {
        return currentQuestion;
    }
}
