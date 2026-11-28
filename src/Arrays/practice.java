package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(2);
        Scanner in = new Scanner(System.in);/*  list.add(6);
        list.add(25);
        list.add(65);
        list.add(8);
        list.add(855);

      /*  System.out.println(list);
        list.remove(2);
        System.out.println(list);
    */
        for (int i = 0; i < 5; i++) {
            list.add(in.nextInt());
            System.out.println(list.get(i));

        }
    }

}