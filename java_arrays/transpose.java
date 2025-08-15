package java_arrays;

public class transpose {
    public static void main(String[] args) {
    int matrix[][]={{1,2,3,4},{5,6,7,8}}; //2 x 4 matrix
        for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[0].length;j++){
    System.out.print(matrix[i][j]+" ");
        }
        System.out.println();
        }
        System.out.println("after transpose");// 4x2 matrix
        for(int j=0;j<matrix[0].length;j++){ //4 columns to 2 columns
            for(int i=0;i<matrix.length;i++){   //2
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
}
}

