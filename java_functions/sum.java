package java_functions;
import java.util.Scanner;
@SuppressWarnings("resource")
public class sum {
    public static int calculateSum(int a,int b){
       int sum=a+b;
       return sum;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a: ");
        int a=sc.nextInt();
        System.out.print("enter b: ");
        int b=sc.nextInt();
        System.out.println("the value of sum is: "+calculateSum(a, b));
    }
}
