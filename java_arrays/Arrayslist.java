package java_arrays;

import java.util.*;
import java.util.Scanner;

public class Arrayslist {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

       ArrayList<Integer> list = new ArrayList<>(5);

       list.add(99);
       list.add(100);
       list.add(101);
       list.add(102);

        System.out.println(list); //[99, 100, 101, 102]

        list.set(1,99);
        list.set(0,98);

        System.out.println(list);

        ArrayList<String> str = new ArrayList<> (5);

        //input
        for(int i=0; i<4; i++){
            str.add(sc.next());
        }

        //output
        for(int i=0; i<4; i++) {
            System.out.print(str.get(i)+" ");
        }

    }
}
