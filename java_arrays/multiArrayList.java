package java_arrays;

import java.util.ArrayList;

public class multiArrayList {
    public static void main(String[] args) {
        
        ArrayList<ArrayList<Integer>>  list = new ArrayList<> (10);

        for(int i=0; i<10; i++){
            list.add(new ArrayList());
        }

      
    }
}
