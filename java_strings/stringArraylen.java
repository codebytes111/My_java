package java_strings;
import java.util.*;
@SuppressWarnings("resource")
public class stringArraylen {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size: ");
        int size=sc.nextInt();
        sc.nextLine();
        String array[] = new String[size];
        System.out.println("Enter the input elements: ");
        for(int i=0;i<size;i++){
            array[i]=sc.nextLine(); //spaces are also counted
        }
        System.out.print("The string elements are: ");
        for(int i=0;i<size;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
        int len=0;
        for(int i=0;i<size;i++){
            len+=array[i].length();
        }
        System.out.println("the combined length of string array is:"+len);
    }
    
}
