import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        Collections.sort(list);
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            res.add(0);
        }
        int left = 0;
        int right = n - 1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                res.set(left, list.get(i));
                left++;
            } else {
                res.set(right, list.get(i));
                right--;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(res.get(i) + " ");
        }
    }
}
