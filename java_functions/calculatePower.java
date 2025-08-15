package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class calculatePower {
    public static double power(int x,int n){
        double result=1;
        int exponent=Math.abs(n);
        for(int i=1;i<=exponent;i++){
            result=result*x;
        }
        if(n<0){
            result=1/result;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter x: ");
        int x=sc.nextInt();
        System.out.print("Enter x power : ");
        int n=sc.nextInt();
       System.out.println("the power is: " +power(x,n));
    }
}
