package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class reverseNumbers {
    public static void reverse(int n){
        for(int i=n;i>=1;i--){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number: ");
        int n=sc.nextInt();
        reverse(n);
    }
}
