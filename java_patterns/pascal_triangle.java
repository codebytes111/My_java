package java_patterns;

public class pascal_triangle {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=5;i++){
            int count=1;
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
             System.out.print(count+" ");
             count=count*(i-j)/j;
            }
            System.out.println();
    }
}
}
//     1 
//    1 1
//   1 2 1
//  1 3 3 1
// 1 4 6 4 1