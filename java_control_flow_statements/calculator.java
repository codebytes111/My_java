package java_control_flow_statements;
import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a value: ");
    int a=sc.nextInt();
    System.out.print("Enter b value: ");
    int b=sc.nextInt();
    System.out.println("Enter your choice below to perform specific operations: \n1.Addition\n2.subtraction\n3.Multiplication\n4.Modulo or Remainder\n5.Division");
    System.out.print("choose a operation(specify number): ");
    int choice=sc.nextInt();
    switch(choice){
        case 1:System.out.println("Addition perfomed: "+(a+b));
        break;
        case 2:System.out.println("subtraction perfomed: "+(a-b));
        break;
        case 3:System.out.println("Multiplication perfomed: "+(a*b));
        break;
        case 4:System.out.println("Modulo perfomed: "+(a%b));
        break;
        case 5:System.out.println("Division perfomed: "+(a/b));
        break;
        default:System.out.println("invalid choice");
        sc.close();
    }
}
}