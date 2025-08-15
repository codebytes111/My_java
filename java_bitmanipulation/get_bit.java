package java_bitmanipulation;
import java.util.Scanner;

//if 3rd bit then take 2nd position.

public class get_bit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a binary number: ");
        int n = sc.nextInt();

        //considering position 
        System.out.println("Enter the position of a bit: ");
        int i = sc.nextInt();

        //Bit Masking
        int c = 1 << i;

        //And operation
        int d = c & n;

            if(d==0){
                System.out.println("the position is 0");
            }
            else{
        System.out.println("the position is 1");
        }
    }
}

// Enter a binary number: 
// 0101
// Enter the position of a bit: 
// 2
// the position is 1