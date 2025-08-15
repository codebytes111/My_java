package java_patterns;

public class half_pyramid {
    public static void main(String[] args) {
        for(int i=1;i<=4;i++){ 
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }   
}

// i=1-->j=1
// i=2-->j=1,2
// i=3-->j=1,2,3
// i=4-->j=1,2,3,4
// *
// **
// ***
// ****
