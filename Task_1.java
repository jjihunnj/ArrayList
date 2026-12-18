import java.util.ArrayList;
import java.util.Scanner;

class Task_1 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        for(int i = 0; i < size; i++){
            int input = in.nextInt();
            if(input < 0) {
                list.add(0);
            }
            else{
                list.add(input);
            }
        }
        for(int item: list){
            System.out.print(item + " ");
        }
    }
}