
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // Default values
    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Constructor with 2 arguments
    Student(int rollNo, String name) {
        this(rollNo, name, "General", 50000.0,
             name.toLowerCase().replace(" ", "") + "@gmail.com");
    }

    // Constructor with 3 arguments
    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0,
             name.toLowerCase().replace(" ", "") + "@gmail.com");
    }

    // Constructor with 4 arguments
    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees,
             name.toLowerCase().replace(" ", "") + "@gmail.com");
    }

    // Copy constructor
    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    // Display method
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
        System.out.println();
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");

        Student s2 = new Student(102, "Bala", "Java");

        Student s3 = new Student(103, "Charan",
                                 "Python", 60000.0);

        Student s4 = new Student(104, "David",
                                 "C++", 70000.0,
                                 "david@gmail.com");

        // Copy constructor
        Student s5 = new Student(s4);

        System.out.println("Student 1");
        s1.display();

        System.out.println("Student 2");
        s2.display();

        System.out.println("Student 3");
        s3.display();

        System.out.println("Student 4");
        s4.display();

        System.out.println("Copied Student");
        s5.display();
    }
}
