import java.util.ArrayList;
import java.util.Scanner;

class Task_5 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        for(int i = 0; i < size; i++){
            int input = in.nextInt();
            list.add(input);
        };
        list.add(0, list.get(size - 1));
        list.remove(size);
        for(int item: list){
            System.out.print(item + " ");
        }
    }
}