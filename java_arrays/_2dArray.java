package java_arrays;

import java.util.Scanner;

@SuppressWarnings("resource")

public class _2dArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter columns: ");
        int cols = sc.nextInt();
        int arr[][]=new int[rows][cols];
        for (int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                // System.out.print("Enter the ["+i+"]["+j+"]row: ");
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.println("The 2d elements taken are: "+i+j+" is: "+arr[i][j]);
            }
        }

    }
}