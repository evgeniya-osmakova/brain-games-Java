package hexlet.code.games;

public class EvenOrNot implements Game {
    private String correctAnswer;
    private int currentQuestion;

    public void play() {
        currentQuestion = (int) (Math.random() * 100);
        var isEven = currentQuestion % 2 == 0;
        correctAnswer = isEven ? "yes" : "no";
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getTask() {
        return "Answer 'yes' if the number is even, otherwise answer 'no'.";
    }

    public int getCurrentQuestion() {
        return currentQuestion;
    }
}
