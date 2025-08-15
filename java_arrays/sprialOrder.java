package java_arrays;

import java.util.*;

@SuppressWarnings("resource")

public class sprialOrder {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int row=sc.nextInt();
    int column=sc.nextInt();
    int spiralArray[][]=new int[row][column];
    for(int i=0;i<row;i++){
        for(int j=0;j<column;j++){
        spiralArray[i][j]=sc.nextInt();
        }
    }
    System.out.println("before spiral order");
    for(int i=0;i<row;i++){
        for(int j=0;j<column;j++){
        System.out.print(spiralArray[i][j]+" ");
    }
}
    System.out.println();
    System.out.println("After spiral order: ");
    int top=0;
    int bottom=row-1;
    int left=0;
    int right=column-1;
    while(top <= bottom && left <= right){

        for(int i=left; i<=right; i++){
            System.out.print(spiralArray[top][i]+" ");
        }
        top++;
        for(int i=top;i<=bottom;i++){
            System.out.print(spiralArray[i][right]+" ");
        }
        right--;
        if(top<=bottom){
        for(int i=right;i>=left;i--){
            System.out.print(spiralArray[bottom][i]+" ");
        }
        bottom--;
    }
        if(left<=right){
        for(int i=bottom;i>=top;i--){
            System.out.print(spiralArray[i][left]+" ");
        }
        left++;
    }
    }
    
}
}
