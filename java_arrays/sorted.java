package java_arrays;

public class sorted {
    public static void main(String[] args) {
        int arr[]={9,4,6,1,8};
        boolean a=true;
        boolean d=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                d=false;
            }
            if(arr[i]<arr[i+1]){
                a=false;
            }
        }
        if(a){
            System.out.println("Array is ascending sorted order.");
        }
        else if(d){
            System.out.println("Array is sorted in descending order.");
        }
        else{
            System.out.println("Array is not sorted");
        }
    }
    
}
