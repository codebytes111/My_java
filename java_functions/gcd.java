package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class gcd {
    public static int divisor(int a, int b){
        // int res=1;
        // int min=(a<b)?a:b;
        // for(int i=1;i<=min;i++)
        // if(a%i==0 && b%i==0){
        //     res=i;
        // }
        // return res;
        //for above if somewhere where the division for both values remainder is 0.
        //gcd(a,b)-->gcd(b,a) so b mod a it continue until b is 0...
        //when b is 0 then a has the gcd ex: 12 mod 8, 8 mod 4 ,4 mod 0
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a: ");
        int a=sc.nextInt();
        System.out.print("enter b: ");
        int b=sc.nextInt();
        System.out.println(" the gcd is" +divisor(a,b));
    }
}
