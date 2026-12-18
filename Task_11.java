import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] parts = line.split(" ");
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < parts.length; i++) {
            list.add(Integer.parseInt(parts[i]));
        }
        Collections.sort(list);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
    }
}