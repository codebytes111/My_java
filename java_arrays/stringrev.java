package java_arrays;

import java.util.Scanner;   

@SuppressWarnings("resource")

public class stringrev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string name: ");
        String name = sc.nextLine();
        char[] arr = name.toCharArray();
        int start=0;
        int end=arr.length-1;
        while(start<end){
            char temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;                        
            start++;
            end--;
        }
        System.out.print("Reversed char array back to string: ");
        System.out.println(new String(arr));

    }
}
