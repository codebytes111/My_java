package java_patterns;
public class butterfly_pattern {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++) {
                System.out.print("*"+" ");
            }
                for(int k=1;k<=2*(n-i);k++){
                System.out.print(" "+" ");
                }
                for(int k=1;k<=i;k++){
                System.out.print("*"+" ");
            }
            System.out.println();
    }
    for(int i=4;i>=1;i--){
        for(int j=1;j<=i;j++){
            System.out.print("*"+" ");
        }
        for(int j=1;j<=2*(n-i);j++){
            System.out.print(" "+" ");
        }
        // for(int k=1;k<=n-i;k++){
        //     System.out.print(" "); even though its 360 we dont to again draw more spaces its already given by 2*(n-1) 
        // }
        for(int k=1;k<=i;k++){
            System.out.print("*"+" ");
        }
        System.out.println();
    }
}
}
// *             * 
// * *         * *
// * * *     * * *
// * * * * * * * *
// * * * * * * * *
// * * *     * * *
// * *         * *
// *             *