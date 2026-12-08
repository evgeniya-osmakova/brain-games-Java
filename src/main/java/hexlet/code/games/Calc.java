package hexlet.code.games;

public class Calc implements Game {
    private String correctAnswer;
    private String currentQuestion;

    public void play() {
        var x = (int) (Math.random() * 3);

        var number1 = (int) (Math.random() * 100);
        var number2 = (int) (Math.random() * 100);
        var number3 = (int) (Math.random() * 10);
        var number4 = (int) (Math.random() * 10);

        switch (x) {
            case 0:
                currentQuestion = number1 + " + " + number2;
                correctAnswer = String.valueOf(number1 + number2);
                break;
            case 1:
                currentQuestion = number1 + " - " + number2;
                correctAnswer = String.valueOf(number1 - number2);
                break;
            case 2:
                currentQuestion = number3 + " * " + number4;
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
