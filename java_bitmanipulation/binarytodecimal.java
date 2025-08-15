package java_bitmanipulation;

import java.util.Scanner;

public class binarytodecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your number: ");
        String n = sc.next();
        
        //if user enter binary then print decimal
        if(n.matches("[01]+")){
            System.out.println("your input is: "+n);
            int decimal = Integer.parseInt(n,2);
            System.out.println("the decimal value is: "+decimal);
        }
        
    }
}

// Enter your number: 1100
// your input is: 1100
// the decimal value is: 12
