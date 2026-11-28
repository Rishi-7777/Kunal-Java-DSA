package Arrays;

import java.util.Arrays;

public class swapinArrays {
    static void swap(int[] arr,int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {10,20,45,677};
        System.out.println(Arrays.toString(arr));
        swap(arr ,0 , 3);
        System.out.println(Arrays.toString(arr));
    }
}
