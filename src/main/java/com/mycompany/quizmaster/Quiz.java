
package com.mycompany.quizmaster;

public class Quiz {

    private String title;
    private int score;
    private int currentQuestion;

    // Creates a new quiz
    public Quiz(String title) {
        this.title = title;
        this.score = 0;
        this.currentQuestion = 0;
    }

    // Starts the quiz
    public void startQuiz() {
        score = 0;
        currentQuestion = 0;
    }

    // Checks the answer and updates the score
    public boolean checkAnswer(Question question, String answer) {
        boolean correct = question.checkAnswer(answer);

        if (correct) {
            score++;
        }

        currentQuestion++;
        return correct;
    }

    // Calculates the final score
    public int calculateScore() {
        return score;
    }

    // Shows the result
    public String showResult() {
        return "Quiz: " + title + "\nScore: " + score;
    }
}
