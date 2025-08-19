import java.util.Scanner;
public class Experiment2 {
    public static void performOperations(int a, int b) {
        int sum=a+b;
        int SUB=a-b;
        int pro=a*b;
        int quo=a/b;
        System.out.println("SUM: "+sum);
        System.out.println("DIFFERENCE: "+SUB);
        System.out.println("PRODUCT: "+pro);
        System.out.println("QUOTIENT: "+quo);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();

        performOperations(a,b);
    }
    

    
}
