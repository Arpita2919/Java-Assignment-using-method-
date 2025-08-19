import java.util.Scanner;
public class Experiment3 {
    public static String checkEvenOdd(int n){  //jb void k jgh string use krenge tho return krte h
        if(n%2==0){
            return"Even";
        }
        else{
            return"odd";
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

       System.out.println(checkEvenOdd(n));
    }

    
}
