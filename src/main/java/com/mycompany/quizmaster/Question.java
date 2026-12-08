
package com.mycompany.quizmaster;

public class Question {

    private String questionText;
    private String[] choices;
    private String correctAnswer;

    // Creates a question with answer choices
    public Question(String questionText, String[] choices,
                    String correctAnswer) {
        this.questionText = questionText;
        this.choices = choices;
        this.correctAnswer = correctAnswer;
    }

    // Gets the question
    public String getQuestionText() {
        return questionText;
    }

    // Gets the answer choices
    public String[] getChoices() {
        return choices;
    }

    // Checks if the answer is correct
    public boolean checkAnswer(String answer) {
        return correctAnswer.equalsIgnoreCase(answer);
    }
}
