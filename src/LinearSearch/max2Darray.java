package LinearSearch;

public class max2Darray {
    static int max(int[][] arr){
        int max = Integer.MIN_VALUE;
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] > max){
                    max = arr[row][col];
                }
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[][] arr = {
                {45,85,63},
                {85,243,41}
        };
        int ans = max(arr);
        System.out.println(ans);
    }
}
