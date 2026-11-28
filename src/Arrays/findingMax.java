package Arrays;

public class findingMax {
    static void max(int[] arr,int start,int end) {
        int max = arr[start];
        for (int i = start; i < end; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
    public static void main(String[] args) {
        int[] arr = {56,78,2,3,999};
        max(arr,0,3);
    }
}
