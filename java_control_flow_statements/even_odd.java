package java_control_flow_statements;
import java.util.*;
public class even_odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println(n+" is a even number.");
            sc.close();
        }
        else{
            System.out.println(n+" is a odd number.");
        }
        
    }
    
}
