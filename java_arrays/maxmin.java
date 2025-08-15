package java_arrays;
import java.util.Scanner;
@SuppressWarnings("resource")

public class maxmin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            System.out.print("Enter the element "+(i+1)+" : ");
            arr[i]=sc.nextInt();
        }
        System.out.println();
        for(int i=0;i<size;i++){
            System.out.println(" the element "+i+" is: "+arr[i]);
        }
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if(arr[i]>max){
                max=arr[i];
            }
            
        }
        System.out.println("the min value is: "+min);
        System.out.println("the max value is: "+max);
    }
    
}
