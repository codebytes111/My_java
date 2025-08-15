package java_arrays;

import java.util.Scanner;

public class searchElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int size=sc.nextInt();
        //taking element input from user.
        int userArray[]=new int[size];
        for(int i=0;i<size;i++){
            System.out.print("Enter the "+(i+1)+" element for the array: ");
              userArray[i]=sc.nextInt();
        }
        //the output of array
        for(int i=0;i<size;i++){
            System.out.println("the "+i+" element is: "+userArray[i]);
        }
        //search for an element from the array by user
        System.out.print("Enter the search element from array: ");
        int search=sc.nextInt();
        boolean found=false;
        for(int i=0;i<size;i++){
            if(userArray[i]==search){
                System.out.println(search+" found at "+i+" index position");
                found=true;
            }
        }
        if(!found){
            System.out.println("The "+search+" element not found in the array");

        }
        sc.close();

    }
    
}
