package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class fibonacci {
public static void series(int n){
    int a=0;
    int b=1;
    for(int i=1;i<=n;i++){
        System.out.print(a+" ");//0; next 0+1 so 1; next=1,a=1,b=1+1=2;
        int next=a+b;
        a=b;
        
        b=next;
    }
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter n: ");
    int n=sc.nextInt();
    series(n);
}
}
