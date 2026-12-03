
import java.util.Scanner;

class GradeProcessor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double w1 = 0.3, w2 = 0.3, w3 = 0.4;

        for (int i = 1; i <= 4; i++) {

            System.out.println("Student " + i);

            System.out.print("Enter three marks: ");
            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();

            double avg = (m1 * w1) + (m2 * w2) + (m3 * w3);

            String grade = avg >= 90 ? "A" :
                           avg >= 75 ? "B" :
                           avg >= 60 ? "C" : "F";

            boolean pass = (avg >= 40) &&
                    ((m1 >= 35 && m2 >= 35) ||
                     (m1 >= 35 && m3 >= 35) ||
                     (m2 >= 35 && m3 >= 35));

            System.out.println("Average: " + avg);
            System.out.println("Grade: " + grade);
            System.out.println("Pass: " + pass);
            System.out.println();
        }

        sc.close();
    }
}

    

