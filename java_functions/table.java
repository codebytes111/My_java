package java_functions;

import java.util.Scanner;
@SuppressWarnings("resource")
public class table {
    public static int funTable(int n,int m){
        for(int i=1;i<=m;i++){
            System.out.println(n +" * "+ i+ " = "+ n*i);
        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of the table : ");
        int n=sc.nextInt();
        System.out.print("Enter how many times the tables should be multiplied with: ");
        int m=sc.nextInt();
        funTable(n,m);
    }
}
