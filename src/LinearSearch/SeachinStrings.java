package LinearSearch;

public class SeachinStrings {
    static boolean searchString(String str,char target){
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        String name = "Rishi";
        char target = 'o';
        System.out.println(searchString(name,target));
    }
}
