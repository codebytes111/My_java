package java_functions;
import java.util.*;
@SuppressWarnings("resource")
public class fprime {
public static boolean primeNumber(int n){
    if(n<=0){
        return false;
        
    }
    for(int i=2;i<=n/2;i++){
        if(n%i==0){
            return false;
        }
    }
    return true;
}
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the value: ");
    int n=sc.nextInt();
    if(primeNumber(n)){
        if(n==1){
            System.out.println("its nether composite nor prime");
        }
        else{
           System.out.println(n+" is prime");
        }
        }
    else{
        System.out.println(n+" is not a prime number");
    }
    }
}

