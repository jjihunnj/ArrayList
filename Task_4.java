import java.util.ArrayList;
import java.util.Scanner;

class Task_4 {
    public static void main(String[] args) {
        ArrayList<Double> list = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        double sum = 0;
        int count = 0;
        for(int i = 0; i < size; i++){
            double input = in.nextDouble();
            if(input < 0) {
                list.add(input);
                count++;
                sum += input;
            }
            else{
                list.add(input);
            }
        }
        System.out.print(count + " " + sum);
    }
}