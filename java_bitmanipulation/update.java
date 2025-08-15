package java_bitmanipulation;

import java.util.Scanner;

public class update {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Enter your position: ");
        int pos = sc.nextInt();

        System.out.print("Enter operation (1 0r 0): ");
        int op = sc.nextInt();

        if(op==1){
              int res = n | (1<<pos);
            System.out.println("the result is: "+res);
        }
        else {
           int res = n & ~(1<<pos);
            System.out.println("the result is: "+res);
        }
    }
}
//get bit -- get a particular bit using bit masking and a & operator of n and bitmask
//set bit -- set a particular bit (changing bit ex: 0101 to 0111 (5 to 7))
// using bitmask 1<<i and using | operator if 0 it makes 1 if 1 its 1. turn on
//clear bit -- change 1 to 0  but  0 remains 0. That means same input repeats turn off
//update bit -- select 1 0r 0 the user input of op makes set or cleat the bit.

