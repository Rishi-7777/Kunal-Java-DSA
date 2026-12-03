package LinearSearch;

import java.util.Arrays;

public class searchIn2DArrays {
    static int[] search(int[][] arr,int target){
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] == target){
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int[][] arr = {
                {78,95,26,55},
                {58,26},
                {545,956,485,236},
                {572,786,621}
        };
        int[] ans = search(arr,545);
        System.out.println(Arrays.toString(ans));
    }
}
