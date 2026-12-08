package hexlet.code.games;

public class Calc implements Game {
    private String correctAnswer;
    private String currentQuestion;

    private String getQuestion(int a, int b, String operand) {
        return a + " " + operand + " " + b;
    }

    public void play() {
        var COUNT_OF_CASES = 3;
        var x = (int) (Math.random() * COUNT_OF_CASES);

        var BIG_MAX_RANGE = 100;
        var SMALL_MAX_RANGE = 10;
        var number1 = (int) (Math.random() * BIG_MAX_RANGE);
        var number2 = (int) (Math.random() * BIG_MAX_RANGE);
        var number3 = (int) (Math.random() * SMALL_MAX_RANGE);
        var number4 = (int) (Math.random() * SMALL_MAX_RANGE);

        var PLUS_OPERAND = "+";
        var MINUS_OPERAND = "-";
        var MULTIPLY_OPERAND = "*";

        switch (x) {
            case 0:
                currentQuestion = getQuestion(number1, number2, PLUS_OPERAND);
                correctAnswer = String.valueOf(number1 + number2);
                break;
            case 1:
                currentQuestion = getQuestion(number1, number2, MINUS_OPERAND);
                correctAnswer = String.valueOf(number1 - number2);
                break;
            case 2:
                currentQuestion = getQuestion(number3, number4, MULTIPLY_OPERAND);
                correctAnswer = String.valueOf(number3 * number4);
                break;
            default:
                break;
        }
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getTask() {
        return "What is the result of the expression?";
    }

    public String getCurrentQuestion() {
        return currentQuestion;
    }
}
