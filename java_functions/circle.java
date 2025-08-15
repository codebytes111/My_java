package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")

public class circle {
    public static float circumference(float r){
       float pi=22f/7f;
       float c=pi*r*2;
       return c;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the radius: ");
        float r=sc.nextFloat();
        System.out.println("The circumference of circle with radius "+r+" is: "+circumference(r));
    }
}
//use Math.pi instead pi*r*2;