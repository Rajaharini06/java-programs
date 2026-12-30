import java.util.Scanner;
public class Binarysubtraction2 {
    public static void main(String args[]){
    Scanner sc = new Scanner (System.in);
        System.out.print("enter first binary number:");
        String a = sc.nextLine();

        System.out.print("Enter the second number:");
        String b = sc.nextLine();

        int n1 = Integer.parseInt(a,2);
        int n2 = Integer.parseInt(b,2);

        int result = n1-n2;

        System.out.println("Subtraction:"+Integer.toBinaryString(result));

        sc.close();



    }
    
}
