package java_control_flow_statements;
import java.util.*;
public class Condition_switch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your choice: ");
        int choice=sc.nextInt();
        switch(choice){
            case 1:System.out.println("hello");
            break;
            case 2:System.out.println("namaste");
            break;
            case 3:System.out.println("Bonjour");
            break;
            default:System.out.println("invalid");
            sc.close();
        }

    }
    
}
