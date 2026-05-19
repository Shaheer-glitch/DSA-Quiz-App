/**
 * Represents a user with login credentials and quiz history.
 */
public class User {
    private String username;
    private String password;
    private MyArrayList<QuizAttempt> quizHistory;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.quizHistory = new MyArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public void addQuizAttempt(QuizAttempt attempt) {
        quizHistory.add(attempt);
    }

    public MyArrayList<QuizAttempt> getQuizHistory() {
        return quizHistory;
    }

    public double getAverageScore() {
        if (quizHistory.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (int i = 0; i < quizHistory.size(); i++) {
            total += quizHistory.get(i).getPercentage();
        }
        return total / quizHistory.size();
    }

    public int getTotalQuizzes() {
        return quizHistory.size();
    }

    public QuizAttempt getLatestAttempt() {
        if (quizHistory.isEmpty()) {
            return null;
        }
        return quizHistory.get(quizHistory.size() - 1);
    }
}