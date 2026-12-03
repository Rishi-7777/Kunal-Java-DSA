package LinearSearch;

public class minimum {
    static int findMin(int[] arr){
        int ans = arr[0];
        for (int i = 1 ; i <arr.length; i++) {
            if (arr[i]<ans){
                ans = arr[i];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {111,88,5,6,999};
        int result = findMin(arr);
        System.out.println(result);
    }

    }

