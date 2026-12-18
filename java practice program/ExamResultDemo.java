
class MyExamination {

    void calculateResult() {
        System.out.println("General Examination");
    }

    static void examType() {
        System.out.println("General Examination");
    }
}

class TheoryExam extends MyExamination {

    @Override
    void calculateResult() {
        System.out.println("Theory Result: 80% Written + 20% Internal");
    }

    static void examType() {
        System.out.println("Theory Examination");
    }

    double calculateResult(double written, double internal) {
        return written * 0.80 + internal * 0.20;
    }
}

class PracticalExam extends MyExamination {

    double calculateResult(double practical, double viva) {
        return practical * 0.60 + viva * 0.40;
    }

    @Override
    void calculateResult() {
        System.out.println("Practical Result: 84.0");
    }
}

class ProjectExam extends MyExamination {

    @Override
    void calculateResult() {
        System.out.println("Project Result: 88.0");
    }
}

public class ExamResultDemo {

    public static void main(String[] args) {

        MyExamination[] exams = {
            new TheoryExam(),
            new PracticalExam(),
            new ProjectExam()
        };

        for (MyExamination e : exams) {
            e.calculateResult();
        }

        System.out.println("\nMethod Hiding:");

        MyExamination obj = new TheoryExam();
        obj.examType();

        System.out.println("\nOverloading:");

        TheoryExam t = new TheoryExam();
        System.out.println("Theory Result: " +
            t.calculateResult(80, 90));
    }
}
