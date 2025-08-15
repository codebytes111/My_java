package java_bitmanipulation;

import java.util.Scanner;

public class setbit {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number/binary number:");
        int n = Integer.parseInt(sc.next(),2);
        System.out.println("The number you taken is: "+n);
        
        //take set position input
        System.out.print("Enter position number: ");
        int pos = sc.nextInt();
        
        //bit masking
        int bitmask = 1 << pos;

        //perform or operation
        int res = bitmask | n;

        System.out.println("The set value is: "+res);
        System.out.println("In binary number is: "+Integer.toBinaryString(res));
    }
}
