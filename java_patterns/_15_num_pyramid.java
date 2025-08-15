package java_patterns;
public class _15_num_pyramid{
    public static void main(String[] args) {
        int num=1;
        for(int i=1;i<=5;i++){ //here in the condition i tried to do i<=15 but i was wrong because
            for(int j=1;j<=i;j++){  //i thought 15 numbers but i got 15 rows.
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
    }
}
// 1
// 2 3
// 4 5 6
// 7 8 9 10
// 11 12 13 14 15