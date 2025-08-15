package java_patterns;

public class diamond_pattern {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=4;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        for(int i=4;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=2;j<=i;j++){
                System.out.print("*"); //here both loops are  same
            }                           //so fist j loop is on i 
            System.out.println();       //and sec j loop is i-1
            }                            //so do j=1 j<=i+i-1 which is 2*i-1
            System.out.println("bewlow is apna college");


       //upper part
       for(int i=1; i<=n; i++) {
           //spaces
           for(int j=1; j<=n-i; j++) {
               System.out.print(" ");
           }
           for(int j=1; j<=2*i-1; j++) {
               System.out.print(j);
           }
           System.out.println();
       }


       //lower part
       for(int i=n; i>=1; i--) {
           //spaces
           for(int j=1; j<=n-i; j++) {
               System.out.print(" ");
           }
           for(int j=1; j<=2*i-1; j++) {
               System.out.print("*");
           }
           System.out.println();
       }

//     | Feature                   | Code 1 (two loops)                              | Code 2 (one loop)                 |
// | :------------------------ | :---------------------------------------------- | :-------------------------------- |
// | Star printing per row     | **Two loops** — left and right stars separately | **One loop** — all stars together |
// | Number of star loops      | 2 per row                                       | 1 per row                         |
// | Readability / simplicity  | Slightly longer and more steps                  | Cleaner and compact               |
// | Middle row duplication    | Yes                                             | Yes                               |
// | Common star count formula | `2*i-1` (achieved via `i` + `i-1` loops)        | `2*i-1` directly in one loop      |
System.out.println("this is practise");
for(int i=1;i<=n;i++){
    for(int j=1;j<=n-i;j++){
        System.out.print(" ");
    }
    for(int j=1;j<=2*i-1;j++){
        System.out.print("*");
    }
    System.out.println();
}
for(int i=4;i>=1;i--){
    for(int j=1;j<=n-i;j++){
        System.out.print(" ");
    }
    for(int j=1;j<=2*i-1;j++){
        System.out.print("*");
    }
    System.out.println();
}
}
    }
    // }
// for(int i=1;i<=7;i++){
//     for(int j=1;j<=7-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//         if(i%2!=0){
//             System.out.print("*"+" ");
//         }
//         else{
//             System.out.print(" ");
//         }
//     }
//     System.out.println();
// }

//       * 

//     * * *

//   * * * * * 

// * * * * * * *
//    *
//   ***
//  *****
// *******
// *******
//  *****
//   ***
//    *
