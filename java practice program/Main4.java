
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String department;

    Student(String name, int age, int rollNo, String department) {
        super(name, age);
        this.rollNo = rollNo;
        this.department = department;
    }

    void display() {
        super.display();
        System.out.println("Roll No: " + rollNo);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesis;

    GraduateStudent(String name, int age, int rollNo,
                    String department, double cgpa, String thesis) {
        super(name, age, rollNo, department);
        this.cgpa = cgpa;
        this.thesis = thesis;
    }

    String result() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesis);
        System.out.println("Result: " + result());
        System.out.println();
    }
}

public class Main4 {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent("Arun", 22, 101, "CSE", 9.2, "AI");
        GraduateStudent s2 = new GraduateStudent("Priya", 23, 102, "IT", 7.5, "Cloud");
        GraduateStudent s3 = new GraduateStudent("Ram", 24, 103, "ECE", 6.2, "IoT");

        s1.display();
        s2.display();
        s3.display();
    }
}
