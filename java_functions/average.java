package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")

public class average {
    public static float avg(int a,int b,int c){
        return (a+b+c)/2;
    }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a value: ");
    int a=sc.nextInt();
    System.out.print("Enter b value: ");
    int b=sc.nextInt();
    System.out.print("Enter c value: ");
    int c=sc.nextInt();
    System.out.println("The average is: "+avg(a,b,c));

}
}

