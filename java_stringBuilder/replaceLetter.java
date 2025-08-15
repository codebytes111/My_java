package java_stringBuilder;

import java.util.Scanner;
@SuppressWarnings("resource")
public class replaceLetter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String name = sc.nextLine();

        StringBuilder sb = new StringBuilder(name);
        int atindex = sb.indexOf("e");
        sb.setCharAt(atindex,'i');
        System.out.println(sb);



    }
    
}
