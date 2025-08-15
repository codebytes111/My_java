package java_functions;

public class infiniteloop {
    public static void loop(int n){
        int i=1;
        do { 
            System.out.println("hello");
              i=i+1;
            
        } while (true);
    }
    public static void main(String[] args) {
        loop(5);
    }
}
// no arguments just do{
//     System.out.println("hello");
// }while(true);
// while(true){
//    statememns
// }
// for(; ;){
//     System.out.println('hello');
// }