package java_functions;
import java.util.*;
@SuppressWarnings("resource")

public class functionEven {
    public static int evenOdd(int n){
        if(n%2==0){
            System.out.println("the number "+n+" is even");
        }
        else{
            System.out.println("the number "+n+" is odd");
        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number to check even or odd: ");
        int n=sc.nextInt();
        evenOdd(n);
    }
}
