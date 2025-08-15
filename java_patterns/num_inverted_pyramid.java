package java_patterns;

public class num_inverted_pyramid {
    public static void main(String[] args) {
        for(int i=5;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
        for(int i=5;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
// 5 5 5 5 5
// 4 4 4 4
// 3 3 3
// 2 2
// 1

// 1 2 3 4 5
// 1 2 3 4
// 1 2 3
// 1 2
// 1