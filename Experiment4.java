import java.util.Scanner;
public class Experiment4 {
    public static int findLargest(int a, int b, int c) {
        if(a>=b && a>=c){
            return a;
        }else if(b>=a && b>=c){
            return b;
        }else{
            return c;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input three numbers
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // Find and print largest
        System.out.println(findLargest(a, b, c));

    }
}
