
package com.mycompany.quizmaster;

public class MultipleChoiceQuestion extends Question {

    private String category;

    public MultipleChoiceQuestion(String questionText,
            String[] choices, String correctAnswer,
            String category) {

        super(questionText, choices, correctAnswer);
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public String[] displayChoices() {
        return getChoices();
    }

    @Override
    public boolean checkAnswer(String answer) {
        return super.checkAnswer(answer.trim());
    }
}
