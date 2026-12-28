import java.util.Scanner;
public class array {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        int []a = new int[5];
        System.out.println("Enter the element:");
        for(int i=0;i<5;i++){
            a[i] = sc.nextInt();
        }
    }
    
}
