package java_patterns;

public class hollow_butterfly {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if(i==j||j==1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            } 
                for(int k=1;k<=2*(n-i);k++){
                    System.out.print(" ");
                } 
                for(int j=1;j<=i;j++){
                   
                    if(i==j||j==1){
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                }
            System.out.println();
        }
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                if(i==j||j==1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            } 
                for(int k=1;k<=2*(n-i);k++){
                    System.out.print(" ");
                } 
                for(int j=1;j<=i;j++){
                    if(i==j||j==1){
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                }
            System.out.println();
        }
// *        *
// **      **
// * *    * *
// *  *  *  *
// *   **   *
// *   **   *
// *  *  *  *
// * *    * *
// **      **
// *        *
System.out.println();
System.out.println();
System.out.println();
for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    for(int j=1;j<=2*(n-i);j++){
        System.out.print(" ");
    }
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    System.out.println();
}
for(int i=n;i>=1;i--){
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    for(int j=1;j<=2*(n-i);j++){
        System.out.print(" ");
    }
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    System.out.println();
}
System.out.println();
System.out.println();
System.out.println();
for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    for(int j=1;j<=n-i;j++){
        System.out.print(" ");
    }
    //  for(int j=1;j<=n-i;j++){
    //     System.out.print(" ");
    // }
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    System.out.println();
}
for(int i=n;i>=1;i--){
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    for(int j=1;j<=n-i;j++){
        System.out.print(" ");
    }
    //  for(int j=1;j<=n-i;j++){
    //     System.out.print(" ");
    // }
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    System.out.println();
}
    }
}