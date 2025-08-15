package java_control_flow_statements;
import java.util.Scanner;
public class age_check {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the age: ");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("above 18 are allowed.");
             sc.close();
        }
        else{
            System.out.println("below 18 are not allowed.");
        }
       
        
    }
    
}
