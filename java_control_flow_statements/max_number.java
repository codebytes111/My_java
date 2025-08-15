package java_control_flow_statements;
import java.util.Scanner;
@SuppressWarnings("resource")
public class max_number{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first value: ");
        int a=sc.nextInt();
        System.out.print("Enter the second value: ");
        int b=sc.nextInt();
        if(a==b){
            System.out.println("Both given values are same.");
        }
        else if(a>b){
            System.out.println("The value of a is greater than b value.");
        }
        else{
            System.out.println("the b value is greater than a value");
        }
    }
}