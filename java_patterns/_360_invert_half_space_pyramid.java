package java_patterns;

public class _360_invert_half_space_pyramid {
    public static void main(String[] args) {
        for(int i=4;i>=1;i--){
             for(int j=1;j<=4-i;j++){
                System.out.print(" "+" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }

// * * * *
//   * * *
//     * *
//       *

        for(int i=4;i>=1;i--){
             for(int j=1;j<=4-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}

// * * * * 
//  * * *
//   * *
//    *


