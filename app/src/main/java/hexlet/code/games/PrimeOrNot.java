package hexlet.code.games;

public class PrimeOrNot implements Game {
    private String correctAnswer;
    private String currentQuestion;

    private boolean isPrime(int x) {
        if (x == 2) {
            return true;
        }

        var isEven = x % 2 == 0;

        if (x < 2 || isEven) {
            return false;
        }

        for (var i = 3; i <= Math.sqrt(x); i += 1) {
            if (x % i == 0) {
                return false;
            }
        }

        return true;
    }

    public void play() {
        var MAX_RANGE = 100;
        var x = (int) (Math.random() * MAX_RANGE);
        currentQuestion = String.valueOf(x);
        correctAnswer = isPrime(x) ? "yes" : "no";
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getTask() {
        return "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
    }

    public String getCurrentQuestion() {
        return currentQuestion;
    }
}
