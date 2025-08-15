package java_functions;
import java.util.Scanner;
@SuppressWarnings("resource")
public class factorial {
    public static int fact(int n){
        if(n<0){
            System.out.println("invalid.");
            return 1;
        }
        int sum=1;
       for(int i=n;i>=1;i--){
        
        sum=sum*i;
       }
    //    System.out.println(sum);
       return sum;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the n value: ");
        int n=sc.nextInt();
        System.out.println(fact(n));
    }
}
