public class nestedloops {
    public static void main(String []args){
        int i;
        for(i=1;i<=5;i++)
        {
            int j;
            for (j=1;j<=i;j++)
                {
            System.out.print("*");
            }
        }
        System.out.println("");
    }
    
}
