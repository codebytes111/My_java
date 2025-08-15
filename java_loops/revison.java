 package java_loops;
// import java.util.Scanner;
// public class prime {
//     public static void main(String[] args) {
//         Scanner sc=new scanner(System.in);
//         int input;
//         do { 
//             if(input%
//         } while (true);
//     }
    
// }

class revison{
    public static void main(String[] args) {
//         System.out.println("Rectangle");
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=4;j++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }
//     System.out.println("hollow rectangle");
//     for(int i=1;i<=4;i++){
//         for(int j=1;j<=4;j++){
//             if(i==1||j==1||i==4||j==4){
//                 System.out.print("*");
//             }
//                 else{
//                     System.out.print(" "); 
//             }
//         }
//         System.out.println();
//     }
//     System.out.println("left half pyramid");
//     for(int i=1;i<=4;i++){
//         for(int j=1;j<=i;j++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }
// System.out.println("right half pyramid");
// int n=4;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }
// System.out.println("Inverted left half pyramid");
// for(int i=4;i>=1;i--){
//     for(int j=1;j<=i;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }
// System.out.println("inverted right half pyramid");
// for(int i=4;i>=1;i--){
//      for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//         System.out.print("*");
//     }
   
//     System.out.println();
// }
// System.out.println("rhombus pattern");
// for(int i=1;i<=4;i++){
//     for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=4;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }
// System.out.println("number pyramid ");
// for(int i=1;i<=5;i++){
//     for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//         System.out.print(i+" ");
//     }
//     System.out.println();
// }
// System.out.println("Pascals Triangle0.");
// for(int i=1;i<=5;i++){
//     int count=1;
//     for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//         System.out.print(count+" ");
//         count=count*(i-j)/j;
//     }
//     System.out.println();
// }
for(int i=1;i<=7;i++){
    for(int j=1;j<=7-i;j++){
        System.out.print(" ");
    }
    for(int j=1;j<=i;j++){
        if(i%2!=0){
            System.out.print("*"+" ");
        }
        else{
            System.out.print(" ");
        }
    }
    System.out.println();
}
}
}