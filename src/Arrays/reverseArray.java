package Arrays;

import java.util.Arrays;

public class reverseArray {
    static void reverse(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while (start<end) {
            swap(arr,start,end);
            start++;
            end--;
        }

    }

    static void swap(int[] arr,int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {95, 68, 36, 42} ;

        reverse(arr);
        System.out.println(Arrays.toString(arr));

    }
}
