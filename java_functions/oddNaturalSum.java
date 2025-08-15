package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class oddNaturalSum{
public static int sum(int n){
    int total=0;
    for(int i=1;i<=n;i+=2){
        total+=i;
    }


    // for(int i=1;i<=n;i++){
    //     if(i%2!=0){
    //         total+=i;
    //     }
    // }


//     int i=1;
//     while(i<=n){
//         if(i%2!=0){
//         total+=i;
//         }
//          i=i+1;
//     }
    
return total;
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("enter the number you want to calculate sum from 1 to : ");
    int n=sc.nextInt();
    int res=sum(n);
    System.out.println("sum of odd natural numbers from 1 to "+n+" is: "+res);
}
}