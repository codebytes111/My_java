// package kunalChannel;

// import java.util.Arrays;
// import java.util.Scanner;

// public class arrayloops {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int rows = sc.nextInt();
//         int cols = sc.nextInt();
//         int[][] arr = new int[rows][cols];

//         for(int i=0;i<rows;i++){
//             for(int j=0;j<cols;j++){
//                 arr[i][j]=sc.nextInt();
//             }
//         }
//          for(int[] num: arr){
//             System.out.println(Arrays.toString(num));
//     }
//     }
// }



// package kunalChannel;

// import java.util.Arrays;
// import java.util.Scanner;

// public class arrayloops {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int rows = sc.nextInt();
        
//         int[][] arr = new int[rows][];

//         for(int i=0;i<rows;i++){
//             int cols = sc.nextInt();
//             for(int j=0;j<cols;j++){
//                 arr[i][j]=sc.nextInt();
//             }
//         }
//          for(int[] num: arr){
//             System.out.println(Arrays.toString(num));
//     }
//     }
// }

package kunalChannel;

import java.util.Arrays;
import java.util.Scanner;


public class arrayloops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[][]=new int[3][3];
        
        // for(int i=0; i<arr.length; i++){
        //     for(int j=0; j<arr[i].length; j++){
        //         arr[i][j] = sc.nextInt();
        //     }
           
        // }
        //  for(int i=0; i<arr.length; i++){
        //     for(int j=0; j<arr[i].length; j++){
        //        System.out.print(arr[i][j] +" ");
        //     }
        //     System.out.println();
        // }
        
        // for(int i=0; i<arr.length;i++){
        //     System.out.print(Arrays.toString(arr[i]));
        // }

        // for(int[] num:arr){
        //     System.out.print(Arrays.toString(num));
        // }  

        // op:1 2 3  4 5 6 7 89 9
// [1, 2, 3][4, 5, 6][7, 89, 9] 

//    for(int[] num:arr){
//     for(int val:num){
//             System.out.print(val+" ");
//         }  
//     }

    //new way
    int a[][] =    {
        {1,2,3},
        {4,5},
        {6,7,8,9}
    };

    // for(int row=0; row<a.length;row++){
    //     for(int col=0; col<a[row].length;col++){
    //         System.out.print(a[row][col]+" ");
    //     }
    //     System.out.println();
    // }
//     for(int[] row:a){
//         for(int va:row){
//         System.out.print(va+" ");
//     }
// }
for(int[] row:a){
        System.out.print(Arrays.toString(row));
}
 }
}