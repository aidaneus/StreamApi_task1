import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        ArrayList<Integer> positiveNum = new ArrayList<>();
        for (int num : list) {
            if (num > 0) {
                positiveNum.add(num);
            }
        }

        ArrayList<Integer> evenNum = new ArrayList<>();
        for (int num : positiveNum) {
            if (num % 2 == 0) {
                evenNum.add(num);
            }
        }
        Collections.sort(evenNum);
        System.out.println(evenNum);
    }
}
