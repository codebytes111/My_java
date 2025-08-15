package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class palindrome {
    public static boolean findPalindrome(int n){
        int original=n;
        int rev=0;
        while(n!=0){
        int digit=n%10;
        rev=rev*10+digit;
        n=n/10;
        }
        return (original==rev);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(findPalindrome(n)){
            System.out.println("It is a palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}
// 📖 Logic to Check Palindrome:
// 1️⃣ Take the original number and store it in a variable (say original)

// 2️⃣ Reverse the number

// Initialize rev = 0

// While number is not zero:

// Get last digit: digit = number % 10

// Add digit to reverse: rev = rev * 10 + digit

// Remove last digit from number: number = number / 10

// 3️⃣ After loop, compare original and rev

// If they are equal → it's a palindrome

// Else → not a palindrome


