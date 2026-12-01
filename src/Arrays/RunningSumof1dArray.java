package Arrays;
import java.util.Arrays;
public class RunningSumof1dArray {
    static int[] sum(int[] arr) {
        if (arr.length == 0) {
            return new int[0];
        }
        int[] runningsum = new int[arr.length];
        runningsum[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            runningsum[i] = arr[i] + runningsum[i - 1];
        }
        return runningsum;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int[] result = sum(arr);
        System.out.println(Arrays.toString(result));
    }
}
