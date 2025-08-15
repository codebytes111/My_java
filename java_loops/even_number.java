package java_loops;

public class even_number{
    public static void main(String[] args) {
        // int i;
        // for(i=0;i<11;i++){
        //     System.out.println(i);
        // }
        // i=0;
        // while(i<5){
        //     System.out.println(i);
        //     i=i+1;
        // }
        // i=0;
        // do {
        //     System.out.println(i);
        //     i=i+1;
        // }while(i<8);
    //EVEN  NUMBERS
      System.out.println("for even number");
    // for(int i=1;i<=10;i++){
    // if(i%2==0){
    // System.out.println(i);
    // }
    // }
    for(int i=2;i<=10;i+=2){
    System.out.println(i);
    }
    System.out.println("while even number");
    int i=2;
    while(i<=10){
        System.out.println(i);
        i=i+2;
    }
      System.out.println("do-while even number");
      int j=2;
      do { 
          System.out.println(j);
          j=j+2;
      } while(j<=10);
    }
}