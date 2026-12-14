
import java.util.Scanner;


public class Exercise_3 {
    public static void main (String []args){
        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number:");
        int num_1 = scanner.nextInt();

        System.out.print("Enter second number:");
        int num_2 = scanner.nextInt();

        int sum = num_1+num_2;
        System.out.println("Sum is:"+sum);

        int mul = num_1*num_2;
        System.out.println("MUl is :"+mul);

        int sub = ( num_1-num_2);
        System.out.println("sub is :"+sub);

        
        
    }
}
