import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<int[]> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new int[]{sc.nextInt(), i + 1});
        }
        Collections.sort(list, (a, b) -> Integer.compare(a[0], b[0]));
        int minDist = Integer.MAX_VALUE;
        int idx1 = 0, idx2 = 0;
        for (int i = 0; i < n - 1; i++) {
            int dist = list.get(i + 1)[0] - list.get(i)[0];
            if (dist < minDist) {
                minDist = dist;
                idx1 = list.get(i)[1];
                idx2 = list.get(i + 1)[1];
            }
        }
        if (idx1 > idx2) {
            int temp = idx1;
            idx1 = idx2;
            idx2 = temp;
        }
        System.out.println(minDist);
        System.out.println(idx1 + " " + idx2);
    }
}