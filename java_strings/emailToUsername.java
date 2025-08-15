package java_strings;
import java.util.Scanner;
@SuppressWarnings("resource")

public class emailToUsername {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your email: ");
        String email = sc.nextLine();
        String user = "";
        for(int i = 0; i < email.length();i++){
            if(email.charAt(i)=='@'){
                break;
            }
            else {
                user+=email.charAt(i);
            }
        }
        System.out.println("your userName is: "+user);

    }
    
}
