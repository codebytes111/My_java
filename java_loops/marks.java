package java_loops;
import java.util.Scanner;
@SuppressWarnings("resource")
public class marks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        do{ 
        System.out.print("enter 1 for grade or 0 to exit: ");
         a=sc.nextInt();
        if(a==1){
        System.out.print("Enter your marks: ");
        int marks=sc.nextInt();
        if(marks>=90 && marks<=100){
        System.out.println("this is good");
        }
        else if(marks>=60 && marks<=89){
        System.out.println("this is also good");
        }
        else{
        System.out.println("need to improve");
        }
    } 
    }while(a!=0);
    
}
}
