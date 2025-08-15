package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")

public class maxAndmin {
    public static int find(int a,int b){
        if(a>b) return a;
        else if(b>a) return b;
        else return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a: ");
        int a=sc.nextInt();
        System.out.print("Enter b: ");
        int b=sc.nextInt();
        int res=find(a,b);
        if(res==-1){
            System.out.println("Both are equal");
        }
        else{
        System.out.println("the bigger value is: "+res);
        }
    }
}
