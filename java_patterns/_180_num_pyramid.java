package java_patterns;

public class _180_num_pyramid {
    public static void main(String[] args) {
        int n=5;
        for(int i=5;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" "+" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
// 1 2 3 4 5 
//   1 2 3 4
//     1 2 3
//       1 2
//         1
