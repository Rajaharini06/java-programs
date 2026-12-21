
abstract class Question {

    String questionText;
    final int marks;

    Question(String questionText, int marks) {
        this.questionText = questionText;
        this.marks = marks;
    }

    abstract int evaluateAnswer(String answer);

    void display() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + marks);
    }
}

class MCQQuestion extends Question {

    String correctAnswer;

    MCQQuestion(String questionText, int marks, String correctAnswer) {
        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }

    int evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            return marks;
        } else {
            return 0;
        }
    }
}

class DescriptiveQuestion extends Question {

    String keyword;

    DescriptiveQuestion(String questionText, int marks, String keyword) {
        super(questionText, marks);
        this.keyword = keyword;
    }

    int evaluateAnswer(String answer) {
        if (answer.toLowerCase().contains(keyword.toLowerCase())) {
            return marks;
        } else {
            return 0;
        }
    }
}

class Main {

    public static void main(String[] args) {

        MCQQuestion q1 = new MCQQuestion(
            "Which language is used for Java programming?",
            5,
            "Java"
        );

        DescriptiveQuestion q2 = new DescriptiveQuestion(
            "What is inheritance in Java?",
            10,
            "parent"
        );

        System.out.println("MCQ QUESTION");
        q1.display();
        System.out.println("Marks Obtained: " +
            q1.evaluateAnswer("Java"));

        System.out.println();

        System.out.println("DESCRIPTIVE QUESTION");
        q2.display();
        System.out.println("Marks Obtained: " +
            q2.evaluateAnswer("Inheritance allows a child class to use parent class properties."));
    }
}
