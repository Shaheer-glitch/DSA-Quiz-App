import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Main Quiz Application with professional GUI using Java Swing.
 * Features: Login/Register, Timed Quiz, Performance Tracking, Manual Data Structures.
 */
public class QuizApp extends JFrame {
    // Data storage (manual collections)
    private static MyArrayList<User> users;
    private static User currentUser;
    
    // GUI Components
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    private JPanel loginPanel;
    private JPanel registerPanel;
    private JPanel menuPanel;
    private JPanel quizPanel;
    private JPanel performancePanel;
    
    // Quiz related
    private QuizSession currentQuizSession;
    
    // Colors for professional look
    private final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private final Color SECONDARY_COLOR = new Color(44, 62, 80);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color WARNING_COLOR = new Color(241, 196, 15);
    
    public QuizApp() {
        initData();
        initGUI();
        setTitle("DSA Quiz Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void initData() {
        users = new MyArrayList<>();
        // Add a demo user
        users.add(new User("demo", "demo123"));
    }
    
    private void initGUI() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(BACKGROUND_COLOR);
        
        createLoginPanel();
        createRegisterPanel();
        createMenuPanel();
        createQuizPanel();
        createPerformancePanel();
        
        mainPanel.add(loginPanel, "login");
        mainPanel.add(registerPanel, "register");
        mainPanel.add(menuPanel, "menu");
        mainPanel.add(quizPanel, "quiz");
        mainPanel.add(performancePanel, "performance");
        
        add(mainPanel);
        cardLayout.show(mainPanel, "login");
    }
    
    private void createLoginPanel() {
        loginPanel = createStyledPanel();
        loginPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel titleLabel = new JLabel("DSA Quiz Application");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        JLabel subtitleLabel = new JLabel("Login to your account");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitleLabel.setForeground(SECONDARY_COLOR);
        
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JTextField usernameField = new JTextField(15);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JPasswordField passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JButton loginBtn = createStyledButton("Login", PRIMARY_COLOR);
        JButton registerBtn = createStyledButton("Create Account", SECONDARY_COLOR);
        JLabel messageLabel = new JLabel("");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        loginBtn.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please enter username and password");
                messageLabel.setForeground(DANGER_COLOR);
                return;
            }
            
            User user = findUser(username);
            if (user != null && user.checkPassword(password)) {
                currentUser = user;
                messageLabel.setText("");
                usernameField.setText("");
                passwordField.setText("");
                updateMenuPanel();
                cardLayout.show(mainPanel, "menu");
            } else {
                messageLabel.setText("Invalid username or password");
                messageLabel.setForeground(DANGER_COLOR);
            }
        });
        
        registerBtn.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
            messageLabel.setText("");
            cardLayout.show(mainPanel, "register");
        });
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        loginPanel.add(titleLabel, gbc);
        gbc.gridy = 1;
        loginPanel.add(subtitleLabel, gbc);
        gbc.gridy = 2;
        loginPanel.add(Box.createVerticalStrut(20), gbc);
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        loginPanel.add(userLabel, gbc);
        gbc.gridx = 1;
        loginPanel.add(usernameField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 4;
        loginPanel.add(passLabel, gbc);
        gbc.gridx = 1;
        loginPanel.add(passwordField, gbc);
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(loginBtn);
        buttonPanel.add(registerBtn);
        loginPanel.add(buttonPanel, gbc);
        gbc.gridy = 6;
        loginPanel.add(messageLabel, gbc);
    }
    
    private void createRegisterPanel() {
        registerPanel = createStyledPanel();
        registerPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel titleLabel = new JLabel("Create New Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        JLabel userLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField(15);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JLabel confirmLabel = new JLabel("Confirm Password:");
        JPasswordField confirmField = new JPasswordField(15);
        confirmField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JButton registerBtn = createStyledButton("Register", PRIMARY_COLOR);
        JButton backBtn = createStyledButton("Back to Login", SECONDARY_COLOR);
        JLabel messageLabel = new JLabel("");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        registerBtn.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String confirm = new String(confirmField.getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("All fields are required");
                messageLabel.setForeground(DANGER_COLOR);
                return;
            }
            
            if (!password.equals(confirm)) {
                messageLabel.setText("Passwords do not match");
                messageLabel.setForeground(DANGER_COLOR);
                return;
            }
            
            if (findUser(username) != null) {
                messageLabel.setText("Username already exists");
                messageLabel.setForeground(DANGER_COLOR);
                return;
            }
            
            users.add(new User(username, password));
            messageLabel.setText("Registration successful! Please login.");
            messageLabel.setForeground(SUCCESS_COLOR);
            usernameField.setText("");
            passwordField.setText("");
            confirmField.setText("");
            
            Timer timer = new Timer(1500, ev -> {
                cardLayout.show(mainPanel, "login");
            });
            timer.setRepeats(false);
            timer.start();
        });
        
        backBtn.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
            confirmField.setText("");
            messageLabel.setText("");
            cardLayout.show(mainPanel, "login");
        });
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        registerPanel.add(titleLabel, gbc);
        gbc.gridy = 1;
        registerPanel.add(Box.createVerticalStrut(30), gbc);
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        registerPanel.add(userLabel, gbc);
        gbc.gridx = 1;
        registerPanel.add(usernameField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        registerPanel.add(passLabel, gbc);
        gbc.gridx = 1;
        registerPanel.add(passwordField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 4;
        registerPanel.add(confirmLabel, gbc);
        gbc.gridx = 1;
        registerPanel.add(confirmField, gbc);
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(registerBtn);
        buttonPanel.add(backBtn);
        registerPanel.add(buttonPanel, gbc);
        gbc.gridy = 6;
        registerPanel.add(messageLabel, gbc);
    }
    
    private void createMenuPanel() {
        menuPanel = createStyledPanel();
        menuPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        
        JLabel welcomeLabel = new JLabel("Welcome, ");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        JButton startQuizBtn = createStyledButton("Start New Quiz", PRIMARY_COLOR);
        startQuizBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        startQuizBtn.setPreferredSize(new Dimension(250, 50));
        
        JButton viewPerformanceBtn = createStyledButton("View Performance", SUCCESS_COLOR);
        viewPerformanceBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        viewPerformanceBtn.setPreferredSize(new Dimension(250, 50));
        
        JButton logoutBtn = createStyledButton("Logout", DANGER_COLOR);
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logoutBtn.setPreferredSize(new Dimension(150, 40));
        
        startQuizBtn.addActionListener(e -> startNewQuiz());
        viewPerformanceBtn.addActionListener(e -> {
            updatePerformancePanel();
            cardLayout.show(mainPanel, "performance");
        });
        logoutBtn.addActionListener(e -> {
            currentUser = null;
            cardLayout.show(mainPanel, "login");
        });
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        menuPanel.add(welcomeLabel, gbc);
        gbc.gridy = 1;
        menuPanel.add(startQuizBtn, gbc);
        gbc.gridy = 2;
        menuPanel.add(viewPerformanceBtn, gbc);
        gbc.gridy = 3;
        menuPanel.add(logoutBtn, gbc);
    }
    
    private void updateMenuPanel() {
        Component[] comps = menuPanel.getComponents();
        for (Component comp : comps) {
            if (comp instanceof JLabel && ((JLabel) comp).getText().startsWith("Welcome")) {
                ((JLabel) comp).setText("Welcome, " + currentUser.getUsername() + "!");
                break;
            }
        }
    }
    
    private void createQuizPanel() {
        quizPanel = createStyledPanel();
        quizPanel.setLayout(new BorderLayout(10, 10));
        quizPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel placeholder = new JLabel("Quiz will appear here", SwingConstants.CENTER);
        placeholder.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        quizPanel.add(placeholder, BorderLayout.CENTER);
    }

    private void startNewQuiz() {
        MyArrayList<Question> questions = QuestionBank.getRandomQuestions(8);
        currentQuizSession = new QuizSession(questions, currentUser);
        currentQuizSession.start(quizPanel, this::returnToMenu);
        cardLayout.show(mainPanel, "quiz");
    }
    
    private void returnToMenu() {
        cardLayout.show(mainPanel, "menu");
    }
    
    private void createPerformancePanel() {
        performancePanel = createStyledPanel();
        performancePanel.setLayout(new BorderLayout(10, 10));
        performancePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton backBtn = createStyledButton("Back to Menu", SECONDARY_COLOR);
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "menu"));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(backBtn, BorderLayout.EAST);
        performancePanel.add(topPanel, BorderLayout.NORTH);
        
        // Content will be populated dynamically
        JLabel placeholder = new JLabel("Select 'View Performance' from menu", SwingConstants.CENTER);
        placeholder.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        performancePanel.add(placeholder, BorderLayout.CENTER);
    }
    
    private void updatePerformancePanel() {
        performancePanel.removeAll();
        performancePanel.setLayout(new BorderLayout(10, 10));
        performancePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton backBtn = createStyledButton("Back to Menu", SECONDARY_COLOR);
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "menu"));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(backBtn, BorderLayout.EAST);
        performancePanel.add(topPanel, BorderLayout.NORTH);
        
        JPanel statsPanel = new JPanel(new GridBagLayout());
        statsPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Statistics cards
        JLabel titleLabel = new JLabel("Performance Dashboard", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        JPanel card1 = createStatCard("Total Quizzes", String.valueOf(currentUser.getTotalQuizzes()), PRIMARY_COLOR);
        JPanel card2 = createStatCard("Average Score", String.format("%.1f%%", currentUser.getAverageScore()), SUCCESS_COLOR);
        
        QuizAttempt latest = currentUser.getLatestAttempt();
        JPanel card3 = createStatCard("Latest Score", latest != null ? String.format("%.1f%%", latest.getPercentage()) : "N/A", WARNING_COLOR);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        statsPanel.add(titleLabel, gbc);
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        statsPanel.add(card1, gbc);
        gbc.gridx = 1;
        statsPanel.add(card2, gbc);
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        statsPanel.add(card3, gbc);
        
        // History table
        JLabel historyLabel = new JLabel("Quiz History", SwingConstants.LEFT);
        historyLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        historyLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        
        String[] columns = {"Date", "Score", "Percentage", "Weak Areas"};
        Object[][] data = new Object[currentUser.getQuizHistory().size()][4];
        
        for (int i = 0; i < currentUser.getQuizHistory().size(); i++) {
            QuizAttempt attempt = currentUser.getQuizHistory().get(i);
            data[i][0] = attempt.getDate();
            data[i][1] = attempt.getScore() + "/" + attempt.getTotalQuestions();
            data[i][2] = String.format("%.1f%%", attempt.getPercentage());
            
            StringBuilder weak = new StringBuilder();
            MyArrayList<String> weakTopics = attempt.getWeakTopics();
            for (int j = 0; j < weakTopics.size() && j < 3; j++) {
                if (j > 0) weak.append(", ");
                weak.append(weakTopics.get(j));
            }
            data[i][3] = weak.toString();
        }
        
        JTable historyTable = new JTable(data, columns);
        historyTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        historyTable.setRowHeight(25);
        historyTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Previous Attempts"));
        
        performancePanel.add(statsPanel, BorderLayout.CENTER);
        performancePanel.add(scrollPane, BorderLayout.SOUTH);
        
        performancePanel.revalidate();
        performancePanel.repaint();
    }
    
    private JPanel createStatCard(String label, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        
        JLabel labelLbl = new JLabel(label, SwingConstants.CENTER);
        labelLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelLbl.setForeground(SECONDARY_COLOR);
        
        JLabel valueLbl = new JLabel(value, SwingConstants.CENTER);
        valueLbl.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLbl.setForeground(color);
        
        card.add(labelLbl, BorderLayout.NORTH);
        card.add(valueLbl, BorderLayout.CENTER);
        
        return card;
    }
    
    private User findUser(String username) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(username)) {
                return users.get(i);
            }
        }
        return null;
    }
    
    private JPanel createStyledPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND_COLOR);
        return panel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizApp());
    }
}

/**
 * Manages the quiz session including timer, scoring, and UI updates.
 */
class QuizSession {
    private MyArrayList<Question> questions;
    private User user;
    private int currentIndex;
    private int score;
    private MyArrayList<Integer> userAnswers; // -1 for unanswered
    private MyArrayList<String> weakTopics;
    
    private JPanel quizPanel;
    private Runnable onComplete;
    
    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup buttonGroup;
    private JLabel timerLabel;
    private JLabel progressLabel;
    private JLabel feedbackLabel;
    private JButton nextButton;
    private JPanel optionsPanel;
    
    private javax.swing.Timer countdownTimer;
    private int timeRemaining;
    private static final int TIME_PER_QUESTION = 20;
    
    public QuizSession(MyArrayList<Question> questions, User user) {
        this.questions = questions;
        this.user = user;
        this.currentIndex = 0;
        this.score = 0;
        this.userAnswers = new MyArrayList<>();
        this.weakTopics = new MyArrayList<>();
        
        for (int i = 0; i < questions.size(); i++) {
            userAnswers.add(-1);
        }
    }
    
    public void start(JPanel quizPanel, Runnable onComplete) {
        this.quizPanel = quizPanel;
        this.onComplete = onComplete;
        buildQuizUI();
        loadQuestion();
    }
    
    private void buildQuizUI() {
        quizPanel.removeAll();
        quizPanel.setLayout(new BorderLayout(10, 10));
        quizPanel.validate();
        
        // Top panel with progress and timer
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        progressLabel = new JLabel();
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        timerLabel = new JLabel();
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        timerLabel.setForeground(new Color(231, 76, 60));
        topPanel.add(progressLabel, BorderLayout.WEST);
        topPanel.add(timerLabel, BorderLayout.EAST);
        
        // Question panel
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setOpaque(false);
        
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        optionsPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        optionsPanel.setOpaque(false);
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        optionButtons = new JRadioButton[4];
        buttonGroup = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Segoe UI", Font.PLAIN, 14));
            optionButtons[i].setOpaque(false);
            buttonGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }
        
        centerPanel.add(questionLabel, BorderLayout.NORTH);
        centerPanel.add(optionsPanel, BorderLayout.CENTER);
        
        // Bottom panel with feedback and next button
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);
        feedbackLabel = new JLabel(" ");
        feedbackLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        nextButton = new JButton("Next Question");
        nextButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nextButton.setBackground(new Color(52, 152, 219));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusPainted(false);
        
        nextButton.addActionListener(e -> handleNext());
        
        bottomPanel.add(feedbackLabel, BorderLayout.WEST);
        bottomPanel.add(nextButton, BorderLayout.EAST);
        
        quizPanel.add(topPanel, BorderLayout.NORTH);
        quizPanel.add(centerPanel, BorderLayout.CENTER);
        quizPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        quizPanel.revalidate();
        quizPanel.repaint();
    }
    
    private void loadQuestion() {
        if (countdownTimer != null) {
            countdownTimer.stop();
        }
        
        if (currentIndex >= questions.size()) {
            finishQuiz();
            return;
        }
        
        Question q = questions.get(currentIndex);
        questionLabel.setText((currentIndex + 1) + ". " + q.getText());
        progressLabel.setText("Question " + (currentIndex + 1) + " of " + questions.size());
        
        String[] options = q.getOptions();
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(options[i]);
            optionButtons[i].setSelected(false);
        }
        buttonGroup.clearSelection();
        
        // Restore previous answer if any
        int savedAnswer = userAnswers.get(currentIndex);
        if (savedAnswer != -1) {
            optionButtons[savedAnswer].setSelected(true);
        }
        
        feedbackLabel.setText(" ");
        nextButton.setEnabled(true);
        
        // Start timer
        timeRemaining = TIME_PER_QUESTION;
        updateTimerDisplay();
        countdownTimer = new javax.swing.Timer(1000, e -> {
            timeRemaining--;
            updateTimerDisplay();
            if (timeRemaining <= 0) {
                countdownTimer.stop();
                handleTimeout();
            }
        });
        countdownTimer.start();
    }
    
    private void updateTimerDisplay() {
        timerLabel.setText("Time left: " + timeRemaining + "s");
        if (timeRemaining <= 5) {
            timerLabel.setForeground(new Color(231, 76, 60));
        } else {
            timerLabel.setForeground(new Color(52, 152, 219));
        }
    }
    
    private void handleTimeout() {
        if (currentIndex >= questions.size()) return;
        
        // No answer selected, mark as incorrect
        int selectedIndex = -1;
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selectedIndex = i;
                break;
            }
        }
        
        Question q = questions.get(currentIndex);
        boolean isCorrect = selectedIndex != -1 && q.isCorrect(selectedIndex);
        
        if (selectedIndex != -1) {
            userAnswers.set(currentIndex, selectedIndex);
            if (isCorrect) {
                score++;
                feedbackLabel.setText("✓ Correct!");
                feedbackLabel.setForeground(new Color(46, 204, 113));
            } else {
                feedbackLabel.setText("✗ Time's up! Correct answer: " + q.getCorrectAnswerText());
                feedbackLabel.setForeground(new Color(231, 76, 60));
                trackWeakTopic(q.getTopic());
            }
        } else {
            userAnswers.set(currentIndex, -1);
            feedbackLabel.setText("✗ Time's up! No answer selected. Correct: " + q.getCorrectAnswerText());
            feedbackLabel.setForeground(new Color(231, 76, 60));
            trackWeakTopic(q.getTopic());
        }
        
        nextButton.setEnabled(true);
        nextButton.setText((currentIndex + 1 == questions.size()) ? "Finish Quiz" : "Next Question");
        
        // Disable options after timeout
        for (JRadioButton btn : optionButtons) {
            btn.setEnabled(false);
        }
        
        if (countdownTimer != null) {
            countdownTimer.stop();
        }
    }
    
    private void handleNext() {
        if (countdownTimer != null) {
            countdownTimer.stop();
        }
        
        // Check current answer
        int selectedIndex = -1;
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selectedIndex = i;
                break;
            }
        }
        
        Question q = questions.get(currentIndex);
        boolean isCorrect = selectedIndex != -1 && q.isCorrect(selectedIndex);
        
        if (selectedIndex != -1) {
            userAnswers.set(currentIndex, selectedIndex);
            if (isCorrect) {
                score++;
                feedbackLabel.setText("✓ Correct!");
                feedbackLabel.setForeground(new Color(46, 204, 113));
            } else {
                feedbackLabel.setText("✗ Incorrect! Correct: " + q.getCorrectAnswerText());
                feedbackLabel.setForeground(new Color(231, 76, 60));
                trackWeakTopic(q.getTopic());
            }
        } else {
            userAnswers.set(currentIndex, -1);
            feedbackLabel.setText("✗ No answer selected. Correct: " + q.getCorrectAnswerText());
            feedbackLabel.setForeground(new Color(231, 76, 60));
            trackWeakTopic(q.getTopic());
        }
        
        currentIndex++;
        
        if (currentIndex >= questions.size()) {
            finishQuiz();
        } else {
            // Re-enable options for next question
            for (JRadioButton btn : optionButtons) {
                btn.setEnabled(true);
            }
            loadQuestion();
        }
    }
    
    private void trackWeakTopic(String topic) {
        boolean exists = false;
        for (int i = 0; i < weakTopics.size(); i++) {
            if (weakTopics.get(i).equals(topic)) {
                exists = true;
                break;
            }
        }
        if (!exists) {
            weakTopics.add(topic);
        }
    }
    
    private void finishQuiz() {
        QuizAttempt attempt = new QuizAttempt(score, questions.size(), weakTopics);
        user.addQuizAttempt(attempt);
        
        // Show result dialog
        String message = String.format(
            "Quiz Complete!\n\nScore: %d/%d (%.1f%%)\n\nWeak Areas: %s",
            score, questions.size(), (score * 100.0) / questions.size(),
            weakTopics.size() > 0 ? weakTopics.get(0) : "None"
        );
        
        JOptionPane.showMessageDialog(quizPanel, message, "Quiz Results", JOptionPane.INFORMATION_MESSAGE);
        
        // Clean up
        if (countdownTimer != null) {
            countdownTimer.stop();
        }
        
        onComplete.run();
    }
}