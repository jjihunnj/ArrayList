import java.util.ArrayList;
import java.util.Scanner;

public class Task_2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        ArrayList<String> list = new ArrayList<>();
        for(int i = 0; i < size; i++) {
            list.add(in.next());
        }
        int count = 0;
        for(String word: list) {
            if(word.charAt(0) == 'A'){
                count++;
            }
        }
        System.out.println(count);
    }
}
