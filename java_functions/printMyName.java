package java_functions;
import java.util.*;
@SuppressWarnings("resource")
public class printMyName {
    public static void Myname(String name) {
        System.out.println("my name is "+name+" and I was called by main function");
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("enter a name to call the function: ");
       String name=sc.next();
       Myname(name);
    }
    
}
