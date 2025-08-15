package java_arrays;
import java.util.*;
public class firstarray {
    public static void main(String[] args) {
        int[] marks=new int[3];
        marks[0]=97;
        marks[1]=97;
        marks[2]=97;
        // System.out.println(marks);
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println("other output way");
        for(int i=0;i<3;i++){
            System.out.println(marks[i]);
        }
       
        System.out.println("other array way");
        int rank[]={1,2,3,4,5};
        for(int i=0;i<5;i++){
            System.out.println(rank[i]);
        }

        System.out.println("other input way using scanner");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int size=sc.nextInt();
        int number[]=new int[size];

        //input of every element
        for(int i=0;i<size;i++){
            System.out.println("Enter the input for "+(i+1)+" element: ");
            number[i]=sc.nextInt();
        }
        //output of every element
        for(int i=0;i<size;i++){
            System.out.println("The "+i+" element is: "+number[i]);
        }
        sc.close();
    }
    
}
