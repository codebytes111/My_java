package java_strings;

import java.util.Scanner;

public class stringReverse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your string: ");
        String name = sc.nextLine();
        System.out.print("your reversed string: ");
        for(int i=name.length()-1;i>=0;i--){
            System.out.print(name.charAt(i));
        }
        sc.close();
        // in this program after reverse the string name remains the same.
    }
}
    
