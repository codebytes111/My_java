package java_bitmanipulation;

import java.util.Scanner;

public class clearbit {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    String n=sc.next();
    
    int decimal;

    //if n is binary
    if(n.matches("[01]+")){
        System.out.println("you entered binary input: "+n);
        decimal = Integer.parseInt(n,2);
        System.out.println("the decimal value is: "+decimal);
    } 
    else{
        System.out.println("You entered decimal value: "+n);
        decimal = Integer.parseInt(n);
        System.out.println("the binary value is: "+Integer.toBinaryString(decimal));
    }

    //consider position to clearbit
    System.out.print("Enter your position: ");
    int pos = sc.nextInt();

    //bit masking
    int bitmask = 1 << pos;

    //and and not operation
    int res = decimal & (~bitmask);

    System.out.println("after clear bit manipulation: "+Integer.toBinaryString(res));
    System.out.println("The decimal value is: "+res);
    
}

}
