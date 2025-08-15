package java_stringBuilder;

import java.util.Scanner;
@SuppressWarnings("resource")

public class emailToUser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your email: ");
        String email = sc.nextLine();
        StringBuilder user = new StringBuilder();

        int atIndex = email.indexOf('@');
        user.append(email.substring(0,atIndex));

        // for(int i = 0; i < email.length(); i++){
        // if(email.charAt(i)=='@')
        // break;
        // else 
        // user.append(email.charAt(i)); 
        // //append uses same object for add character
        // }
        
        System.out.println("The username is: "+user);

    }
    
}
