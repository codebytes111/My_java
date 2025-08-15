package java_arrays;

import java.util.Scanner;
@SuppressWarnings("resource")
public class usenames {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your array size: ");
        int size=sc.nextInt();
        String name[]=new String[size];
        //input for string datatype array
        for(int i=0;i<size;i++){
            System.out.print("Enter your string name for "+(i+1)+" Element: ");
            name[i]=sc.next();
        }

        //output of arrays
        for(int i=0;i<size;i++){
            System.out.println("The element of "+i+" in string array is: "+name[i]);
        }
    }
    
}
