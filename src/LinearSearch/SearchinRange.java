package LinearSearch;

public class SearchinRange {
    static int linearSearchinRange(int[] arr, int target, int start, int end){
        if (arr.length == 0){
            return -1;
        }
        for (int i = start; i <=end; i++) {
            int element = arr[i];
            if (element == target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {34,76,7,854,33,25,988,455};
        int target = 33;
        int start = 2;
        int end = 6;
        System.out.println(linearSearchinRange(arr,target,start,end));
    }
}
