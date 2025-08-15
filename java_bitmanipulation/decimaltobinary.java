package java_bitmanipulation;

import java.util.Scanner;

public class decimaltobinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal value: ");
        int n=sc.nextInt();
        System.out.println("Enter value is: "+n);
        System.out.println("convert decimal to binary: "+Integer.toBinaryString(n));
    }
}

// Enter decimal value: 5
// Enter value is: 5
// convert decimal to binary: 101