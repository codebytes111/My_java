package java_functions;
import java.util.*;
@SuppressWarnings("resource")
public class mutliply {
    public static int calculateProduct(int a,int b){
        return a*b;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a: ");
        int a=sc.nextInt();
        System.out.print("Enter b: ");
        int b=sc.nextInt();
        System.out.println(a+" * "+b+ " is: "+calculateProduct(a,b));
    }
    
}
