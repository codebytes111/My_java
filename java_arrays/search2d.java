package java_arrays;

import java.util.Scanner;

@SuppressWarnings("resource")

public class search2d {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int r=sc.nextInt();
    int c=sc.nextInt();
    int[][] arr=new int[r][c];
    for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            arr[i][j]=sc.nextInt();
        }
    }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        int search=sc.nextInt();
        boolean found=false;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(arr[i][j]==search){
                    System.out.println("The search element found at "+i+j);
                    found=true;
                }
            }
    }
    if(!found){
         System.out.println("Search element not found");
    }
    }
    
}
