
package com.mycompany.quizmaster;

import javax.swing.*;
import java.awt.*;

public class QuizMaster {

    private static Quiz quiz = new Quiz("QuizMaster");
    private static int current = 0;

    private static Question[] questions = {
        new MultipleChoiceQuestion("What is the capital of France?",
    new String[]{"London", "Paris", "Rome", "Madrid"},
    "Paris", "Geography"),

        new Question("What is 5 + 7?",
            new String[]{"10", "11", "12", "13"}, "12"),

        new Question("Which planet is the largest?",
            new String[]{"Earth", "Mars", "Jupiter", "Venus"}, "Jupiter"),

        new Question("How many days are in a week?",
            new String[]{"5", "6", "7", "8"}, "7"),

        new Question("What is the largest ocean?",
            new String[]{"Atlantic", "Pacific", "Indian", "Arctic"}, "Pacific"),

        new Question("What is 9 x 3?",
            new String[]{"18", "21", "27", "30"}, "27"),

        new Question("Which animal is the tallest?",
            new String[]{"Lion", "Elephant", "Giraffe", "Horse"}, "Giraffe"),

        new Question("How many months are in a year?",
            new String[]{"10", "11", "12", "13"}, "12"),

        new Question("Which planet is known as the Red Planet?",
            new String[]{"Mars", "Earth", "Saturn", "Mercury"}, "Mars"),

        new Question("What is 100 divided by 10?",
            new String[]{"5", "10", "15", "20"}, "10")
    };

    private static JLabel questionLabel = new JLabel();
    private static JLabel scoreLabel = new JLabel("Score: 0");
    private static JLabel progressLabel = new JLabel();
    private static JLabel feedback = new JLabel("Choose an answer.");

    private static JButton[] buttons = new JButton[4];
    private static JButton next = new JButton("Next Question");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(QuizMaster::createGUI);
    }

    public static void createGUI() {

        JFrame frame = new JFrame("QuizMaster");
        frame.setSize(600, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(10, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        panel.setBackground(new Color(235, 240, 250));

        JLabel title = new JLabel("QuizMaster", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        panel.add(title);
        panel.add(progressLabel);
        panel.add(questionLabel);

        // Create four answer buttons
        for (int i = 0; i < 4; i++) {
            buttons[i] = new JButton();
            final int choice = i;

            buttons[i].addActionListener(e -> checkAnswer(choice));
            panel.add(buttons[i]);
        }

        panel.add(feedback);
        panel.add(scoreLabel);
        panel.add(next);

        next.addActionListener(e -> {
            if (current == questions.length) {
                current = 0;
                quiz.startQuiz();
                scoreLabel.setText("Score: 0");
                next.setText("Next Question");
                displayQuestion();
            } else {
                current++;

                if (current < questions.length) {
                    displayQuestion();
                } else {
                    displayResult();
                }
            }
        });

        displayQuestion();

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Displays the current question and choices
    public static void displayQuestion() {

        Question q = questions[current];

        progressLabel.setText("Question " + (current + 1)
                + " of " + questions.length);

        questionLabel.setText(q.getQuestionText());

        for (int i = 0; i < 4; i++) {
            buttons[i].setText(q.getChoices()[i]);
            buttons[i].setEnabled(true);
        }

        feedback.setText("Choose an answer.");
        next.setEnabled(false);
    }

    // Checks the selected answer
    public static void checkAnswer(int choice) {

        String answer = questions[current].getChoices()[choice];

        if (quiz.checkAnswer(questions[current], answer)) {
            feedback.setText("Correct!");
            feedback.setForeground(new Color(0, 130, 0));
        } else {
            feedback.setText("Incorrect!");
            feedback.setForeground(Color.RED);
        }

        scoreLabel.setText("Score: " + quiz.calculateScore());

        for (JButton button : buttons) {
            button.setEnabled(false);
        }

        next.setEnabled(true);
    }

    // Displays the final score
    public static void displayResult() {

        questionLabel.setText("Quiz Completed!");
        progressLabel.setText("Final Results");

        feedback.setForeground(Color.BLACK);
        feedback.setText("You scored " + quiz.calculateScore()
                + " out of " + questions.length);

        next.setText("Restart Quiz");
        next.setEnabled(true);
    }
}
