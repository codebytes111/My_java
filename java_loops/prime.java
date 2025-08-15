package java_loops;
import java.util.*;
@SuppressWarnings("resource")
public class prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a integer value: ");
        int n=sc.nextInt();
        boolean isprime = true;
        if(n<=1){
        isprime = false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                isprime=false;
                break;
            }

        }
        // int c=2;
        // while(c<=Math.sqrt(n)){
        //     if(n%c==0){
        //         isprime = false;
        //         break;
        //     }
        //     c=c+1;
        // }
if(isprime){
    System.out.println(n+" is a prime number");
}
else{
    System.out.println(n+" is not a prime number");
}












//         boolean isPrime=true;
//         if(n<=1){
//             isPrime=false;
//         }
//         else{
//         for(int i=2;i<n;i++){
//             if(n%i==0){
//                 isPrime=false;
//             }
//         }
//     }
//     if(isPrime)
//     System.out.println(n+" is a prime number");
//     else
//     System.out.println(n+" is not a prime");
}
}
