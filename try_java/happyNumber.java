package try_java;
import java.util.Scanner;
public class happyNumber {

    public static int cal(int x){
        int sum = 0;
        while(x!=0){
        int digit = x%10;
        sum += digit*digit;
        x/=10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        while(true){

        }
    }
    
}
