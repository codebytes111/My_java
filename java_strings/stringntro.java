package java_strings;
import java.util.Scanner;
@SuppressWarnings("resource")
public class stringntro {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the first name: ");
    String name1 = sc.nextLine();
    System.out.print("Enter the last name: ");
    String name2 = sc.nextLine();
    System.out.println("fullname: " + name1 + " " + name2);
    String fullname=name1+ " " + name2;
    System.out.println("length of fullname: "+fullname.length());
    System.out.println("print each char using charAt(index)");
    for(int i=0;i<fullname.length();i++){
        System.out.println(fullname.charAt(i));
    }
    System.out.println("substring(beg index, end index) used and end index used here is excluded.");
    System.out.println(fullname.substring(0,5)); //starts from 0 index and ends on 4 index.
    System.out.println(fullname.substring(0)); //the string 
    System.out.println(fullname.substring(0,6)); //when input is less string index out of bounds

}
    
}
