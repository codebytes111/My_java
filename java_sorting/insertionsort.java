package java_sorting;

import java.util.Scanner;

public class insertionsort {

    public static void printArray(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        System.out.print("Enter elements: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        
        for(int i=1; i<arr.length; i++){
            int current = arr[i];
            int j=i-1;
            while(j>=0 && arr[j] > current){
                int temp = arr[i];
                 arr[i] = arr[j];
                 arr[j] = temp;
            }
            }
            printArray(arr);
        }


    }
