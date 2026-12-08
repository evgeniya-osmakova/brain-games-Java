package hexlet.code.games;

public class Progression implements Game {
    private String correctAnswer;
    private String currentQuestion;

    private int getElement(int start, int index, int step) {
        return start + index * step;
    }

    public void play() {
        var MAX_LENGTH_VALUE = 10;
        var MIN_LENGTH_VALUE = 5;

        var length = (int) (Math.random() * MAX_LENGTH_VALUE);

        if (length < MIN_LENGTH_VALUE) {
            length = MIN_LENGTH_VALUE + length;
        }

        var MAX_START_ELEMENT = 100;
        var start = (int) (Math.random() * MAX_START_ELEMENT);

        var MAX_STEP = 5;
        var step = (int) (Math.random() * MAX_STEP);

        var missedElement = (int) (Math.random() * length);

        var sequence = new StringBuilder();

        for (var i = 0; i < length; i++) {
            var nextElem = getElement(start, i, step);

            if (i == missedElement) {
                sequence.append(".. ");
                correctAnswer = String.valueOf(nextElem);
                currentQuestion = sequence.toString().trim();
                continue;
            }

            sequence.append(nextElem);
            sequence.append(" ");
        }

        currentQuestion = sequence.toString().trim();
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getTask() {
        return "What number is missing in the progression?";
    }

    public String getCurrentQuestion() {
        return currentQuestion;
    }
}
