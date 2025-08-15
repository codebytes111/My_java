package java_bitmanipulation;

import java.util.Scanner;

public class togglebit {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int pos = sc.nextInt();
    int mask = 1<<pos;
    int result = n ^ mask;
    System.out.println(Integer.toBinaryString(n));
    System.out.println(Integer.toBinaryString(result));
    }
}
