
# QuizMaster Implementation Manual

## Project Overview
QuizMaster is a Java application that uses Java Swing to create an interactive quiz. The project was developed using NetBeans and Maven.

## Class Design

### Question.java
This class stores the question text, answer choices, and correct answer. It includes methods to retrieve questions and check answers.

### Quiz.java
This class manages the quiz score, checks answers, and resets the score when the quiz restarts.

### MultipleChoiceQuestion.java
This class extends the Question class. It includes a category field and overrides the checkAnswer method.

### QuizMaster.java
This is the main class that creates the graphical user interface. It displays questions, answer buttons, feedback, scores, and final results.

## UML Class Diagram

```mermaid
classDiagram
    class Question {
        -String questionText
        -String[] choices
        -String correctAnswer
        +getQuestionText()
        +getChoices()
        +checkAnswer(String answer)
    }

    class MultipleChoiceQuestion {
        -String category
        +getCategory()
        +displayChoices()
        +checkAnswer(String answer)
    }

    class Quiz {
        -String title
        -int score
        +startQuiz()
        +checkAnswer(Question question, String answer)
        +calculateScore()
    }

    class QuizMaster {
        -int current
        -Question[] questions
        +main(String[] args)
        +createGUI()
        +displayQuestion()
        +checkAnswer(int choice)
        +displayResult()
    }

    Question <|-- MultipleChoiceQuestion
    QuizMaster --> Quiz
    QuizMaster o-- Question
    Quiz ..> Question
```

## Object-Oriented Programming Concepts

- Encapsulation: Private fields are accessed through public methods.
- Inheritance: MultipleChoiceQuestion extends Question.
- Polymorphism: MultipleChoiceQuestion overrides the checkAnswer method.
- Arrays: Arrays store questions, answer choices, and buttons.
- Loops: Loops display answer choices and manage buttons.
- Conditions: If-else statements check answers and control quiz progress.

## Graphical User Interface
Java Swing is used to create the application window, labels, panels, and buttons. Action listeners respond when users select answers or move to the next question.

## Testing
I ran the application in NetBeans and completed the quiz to check that the questions, answer buttons, and scoring worked.

## Individual Contribution
This project was completed individually. I worked on the application design, UML diagram, Java classes, graphical interface, testing, and documentation.

## Conclusion
This project helped me understand how Java classes work together and how object-oriented programming can be used to create an interactive application.
