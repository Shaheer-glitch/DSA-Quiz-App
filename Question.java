/**
 * Represents a multiple-choice question with options and correct answer.
 */
public class Question {
    private String text;
    private String[] options;  // 4 options
    private int correctAnswerIndex; // 0-3
    private String topic;

    public Question(String text, String[] options, int correctAnswerIndex, String topic) {
        this.text = text;
        this.options = new String[4];
        System.arraycopy(options, 0, this.options, 0, options.length);
        this.correctAnswerIndex = correctAnswerIndex;
        this.topic = topic;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        String[] copy = new String[4];
        System.arraycopy(options, 0, copy, 0, options.length);
        return copy;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    public String getTopic() {
        return topic;
    }

    public boolean isCorrect(int selectedIndex) {
        return selectedIndex == correctAnswerIndex;
    }

    public String getCorrectAnswerText() {
        return options[correctAnswerIndex];
    }
}