package java_loops;
import java.util.Scanner;
public class menu_driven_loop {
   public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
       int input;


       do {
        System.out.print("Enter your marks: ");
           int marks = sc.nextInt();
           if(marks >= 90 && marks <= 100) {
               System.out.println("This is Good");
           } else if(marks >= 60 && marks <= 89) {
               System.out.println("This is also Good");
           } else if(marks >= 0 && marks <= 59) {
               System.out.println("This is Good as well");
           } else {
               System.out.println("Invalid");
           }


           System.out.print("Want to continue ? (yes(1) or no(0))");
           input = sc.nextInt();
            sc.close();
      
       } while(input == 1);
      
   }   
}

// import java.util.Scanner;
// public class menu_driven_loop {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner(System.in);
//         int a;
//         do{
//         System.out.println("Enter a your input: ");
//         a=sc.nextInt();
//             System.out.print("Enter your marks: ");
//             int marks=sc.nextInt();
//             if(marks>=90 && marks<=100){
//                 System.out.println("This is good number");
//             }
//             else if(marks<=89 && marks>=60){
//                 System.out.println("this is also good");
//             }
//             else if(marks<=59){
//                 System.out.println("your waste");
//             }
//             else{
//                 System.out.println("enter a valid number");
//             }
//             System.out.println("want to continue?? yes(1) or no(0)");
//             a=sc.nextInt();
//     }while(a!=0);
//         sc.close();
//     }
// }
// import java.util.Scanner;
// public class menu_driven_loop {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner(System.in);
//         int a;
//         do{
//         System.out.println("Enter a number 1 or 0: ");
//         a=sc.nextInt();
//         if(a==1){
//             System.out.print("Enter your marks: ");
//             int marks=sc.nextInt();
//             if(marks>=90 && marks<=100){
//                 System.out.println("This is good number");
//             }
//             else if(marks<=89 && marks>=60){
//                 System.out.println("this is also good");
//             }
//             else if(marks<=59){
//                 System.out.println("your waste");
//             }
//          else{
//                 System.out.println("enter a valid number");
//             }
//             System.out.println("want to continue?? yes(1) or no(0)");
//             a=sc.nextInt();
//         }
//     }while(a!=0);
//         sc.close();
//     }
// }


