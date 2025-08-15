package java_functions;
import java.util.Scanner;
@SuppressWarnings("resource")
public class revision {
    public static int gcd(int a,int b) {
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static int lcm(int c,int d){
        return c*d/gcd(c,d);
    }
    public static int sum(int n){
        int s=0;
        int i=1;
        while(i<=n){
            s+=i;
            i++;
        }
        return s;
    }
    public static boolean perfectNumber(int np){
        int su=0;
        for(int i=1;i<=np/2;i++){
            if(np%i==0){
                su+=i;
            }
        }
        return su==np;
    }
    public static boolean ispalindrome(String s){
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;

    }
    public static double power(double x,int p){
        double result=1;
        int e=Math.abs(p);
        for(int i=1;i<=e;i++){
            result*=x;
        }
        if(p<0){
            result= 1/ result;
        }
        return result;
    }
    public static int binary(int num){
        int decimal=0;
        int exp=0;
        while(num!=0){
            int digit=num%10;
            decimal+=digit*power(2,exp);
            exp++;
            num/=10;
        }
        return decimal;
    }
    public static boolean leap(int year){
        return (year%4==0 && year%100!=0)||(year%400==0);
    }
    public static int counts(int n){
        int res=0;
        while(n!=0){
            res++;
            n/=10;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a for gcd calculation: ");
        int a=sc.nextInt();
        System.out.print("Enter b for gcd calculation: ");
        int b=sc.nextInt();
        System.out.print("Enter c for lcm calculation: ");
        int c=sc.nextInt();
        System.out.print("Enter d for lcm calculation: ");
        int d=sc.nextInt();
        System.out.print("Enter n for sum of numbers calculation: ");
        int n=sc.nextInt();
        System.out.print("Enter np for perfect number calculation: ");
        int np=sc.nextInt();
        System.out.print("Enter num for binary number calculation: ");
        int num=sc.nextInt();
        System.out.print("Enter x for power calculation: ");
        double x=sc.nextDouble();
        System.out.print("Enter p for power calculation: ");
        int p=sc.nextInt();
        System.out.print("Enter year for leap year calculation: ");
        int year=sc.nextInt();
        System.out.print("Enter string for palindrome: ");
        String s=sc.next();
        
        System.out.println("The count of number "+n+" is "+counts(n));
        System.out.println("The gcd of two numbers is "+gcd(a,b));
        System.out.println("The Lcm of two numbers is "+lcm(c,d));
        System.out.println("The sum of "+n+" is "+sum(n));
        if(perfectNumber(np)){
            System.out.println(np+" It is a perfect number");
        }else{
             System.out.println(np+" It is not a perfect number");
        }
        if(ispalindrome(s)){
            System.out.println(s+" It is a palindrome");
        }else{
             System.out.println(s+" It is not a palindrome");
        }
        System.out.println("The power of "+x+" to the power of " +p+" is "+power(x,p));
        System.out.println(" the binary "+num+" to decimal is "+binary(num));
        if(leap(year)){
            System.out.println(+year+" is a leap year");
        } else{
            System.out.println(+year+" is not a leap year");
        }
    }
}
