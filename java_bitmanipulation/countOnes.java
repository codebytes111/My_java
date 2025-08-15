package java_bitmanipulation;

import java.util.Scanner;

public class countOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        // int count = 0;
//         int num = n;
//         while(num != 0){
//             if((num & 1)==1){
//                 count++;
//             }
//             num = num>>1;
//         }
//         System.out.println("number of 1 is: "+count);
//     }
// }

       
        int count = 0;
        for(int i=0; i < n.length(); i++){
        if(n.charAt(i)=='1'){
        count++;
        }
    }
    System.out.println(count);
}
}

