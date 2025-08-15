package java_strings;

import java.util.Scanner;
@SuppressWarnings("resource")
public class stringCompare {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter name1: ");
        String name1=sc.nextLine();
        System.out.print("Enter name2: ");
        String name2=sc.nextLine();
        if(name1.equals(name2)){
            System.out.println("both are equal");
        }
        else{
            System.out.println("not equal");
        }
        //do not use == to check string
        // if(name1==name2){
        //     System.out.println("used === equal");
        // }
        // else{
        //     System.out.println("== not equal");
        // }
        //if strings create in the program itself then == works but if the input is created using object then they need to be  used with name.equals(name2)
    }
    
}
