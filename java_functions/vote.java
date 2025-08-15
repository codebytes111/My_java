// package java_functions;

// import java.util.Scanner;

// public class vote {
//     public static void eligible(int age){
//         if(age>=18){
//             System.out.println("Your'e eligible to vote.");
//         }
//         else{
//             System.out.println("You're are not eligible to vote");
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter your age: ");
//         int age=sc.nextInt();
//         eligible(age);

//     }
// } 
//or
package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class vote {
    public static boolean eligible(int age){
      return age>=18;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age=sc.nextInt();
          if(eligible(age)){
            System.out.println("Your'e eligible to vote.");
        }
        else{
            System.out.println("You're are not eligible to vote");
        }

    }
}


