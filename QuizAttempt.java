import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Stores a single quiz attempt result for a user.
 */
public class QuizAttempt {
    private int score;
    private int totalQuestions;
    private double percentage;
    private String date;
    private MyArrayList<String> weakTopics;

    public QuizAttempt(int score, int totalQuestions, MyArrayList<String> weakTopics) {
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.percentage = (score * 100.0) / totalQuestions;
        this.date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        this.weakTopics = weakTopics;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getDate() {
        return date;
    }

    public MyArrayList<String> getWeakTopics() {
        return weakTopics;
    }

    public String getFormattedResult() {
        return String.format("%s: %d/%d (%.1f%%)", date, score, totalQuestions, percentage);
    }
}