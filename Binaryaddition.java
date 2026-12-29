public class Binaryaddition {
    String add(String a,String b){
        int i = a.length()-1;
        int j = b.length(0-1);
        int c = 0;
        int b1,b2,sum;
        String res = "";
        while (i>=0||j>=0||c!=0)
        {
            b1 =(i>=0)?a.charAt(i) -'0':0;
            b1 = (i>=0)?charAt(i)-'0':0;
            sum = b1+b2+c;
            c = sum%2;
            Sum = sum/2;
            res = sum+res;
            i--;
            j--;

        }
        return res;
     }
    
 public static void main(String[] args) {

        Binaryaddition obj = new Binaryaddition();

        String result = obj.add("1011", "1101");

        System.out.println("Binary Addition: " + result); 
    }
}
