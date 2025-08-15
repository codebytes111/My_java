package java_strings;

import java.util.Scanner;
@SuppressWarnings("resource")
public class letterReplace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String original = sc.nextLine();
        String result="";
        
        System.out.println("After replacing e with i");

        for(int i = 0; i < original.length(); i++) {
            if(original.charAt(i)=='e'){
                result+='i';
            }
            // else if(original.charAt(i)=='E'){
            //     result+='I';
            // }
            else{
                result+=original.charAt(i);
            }
        }

        System.out.println(result);

    }
    
}

