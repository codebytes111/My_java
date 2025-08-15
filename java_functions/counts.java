package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class counts {
    public static void display(){
        Scanner sc=new Scanner(System.in);
        int positivecount=0;
        int negativecount=0;
        int zerocount=0;
        char choice;
        do { 
            System.out.print("Enter a number: ");
            int n=sc.nextInt();
            if(n>0)
            positivecount++;
            else if(n<0)
            negativecount++;
            else
            zerocount++;
            System.out.println("Do you want to continue:(y/n): ");
            choice=sc.next().charAt(0);
        } while(choice=='y');
        System.out.println("positive counts: "+positivecount);
        System.out.println("negative counts: "+negativecount);
        System.out.println("zero counts: "+zerocount);
    }
    public static void main(String[] args) {
        display();
    }
}























//     public static void display(int n){
//             int count=0;
//             if(n>0){
//                 count+=n;
//             }
//             System.out.println("positive count: "+count);
//             if (n>0) {
//                 count+=n;
//             }
//             System.out.println("negative count: "+count);
//             if(n==0 ){
//                 count+=n;
//             }
//             System.out.println("zeros count: "+count);
//         }

//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter how many numbers you want type: ");
//         int m=sc.nextInt();
//         for(int i=1;i<=m;i++){
//         System.out.print("Enter the number: ");
//         int n=sc.nextInt();
//         }
//         display(n,m);
//     }
    
// }
