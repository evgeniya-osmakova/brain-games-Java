package hexlet.code.games;

public interface Game {
    void play();
    String getCorrectAnswer();
    String getTask();
    String getCurrentQuestion();
}
