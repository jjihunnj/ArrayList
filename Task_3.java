import java.util.ArrayList;
import java.util.Scanner;

public class Task_3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < a; i++) {
            list.add(in.nextInt());
        }
        for(int i = 0; i < b; i++) {
            list.add(in.nextInt());
        }
        for(Integer num: list){
            System.out.print(num + " ");
        }
    }
}
