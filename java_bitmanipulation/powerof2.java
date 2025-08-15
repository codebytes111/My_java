package java_bitmanipulation;
import java.util.Scanner;
public class powerof2 {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        int find = sc.nextInt();
        if(find > 0 && (find & (find -1 ))==0){
            System.out.println("it is a power of 2");
        }
        else {
            System.out.println("not a power");
        }
    }
}


        // int value =1;
        // while(value < find){
        //     value *= 2;
        // }
        // if(value == find ){
        //     System.out.println("it is power of 2");
        // }
        // else{
        //     System.out.println("not an power");
        // }
    //     public static double power(int x, int n) {
    //     double res=1;
    //     int expo = Math.abs(n);
    //     for(int i = 1; i <= expo; i++){
    //         res *= x;
    //     }
    //     if(n < 0){
    //         res = 1/res;
    //     }

    //     return res;
    // }
