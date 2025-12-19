import java.util.Scanner;

public class ClassC {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        Scanner sc = new Scanner("3\n" +
                "50 100\n" +
                "100 200\n" +
                "4\n" +
                "50 100 50\n" +
                "40 110 40\n" +
                "0");


        int first;


        while (sc.hasNext()) {
            first = sc.nextInt();

            if (first == 0) {
                break;
            }

            int[] train = new int[first - 1];
            int[] donkey = new int[first - 1];
            for (int i = 0; i < first - 1; i++) {
                train[i] = sc.nextInt();
            }

            for (int i = 0; i < first - 1; i++) {
                donkey[i] = sc.nextInt();
            }

            int trainSum = 0;
            int donkeySum = 0;
            int result = 0;

            for (int i = 0; i < first - 1; i++) {
                if (train[i] > donkey[i]) {
                    result++;
                }
                trainSum += train[i];
                donkeySum += donkey[i];
            }

            if (trainSum > donkeySum) {
                result++;
            }

            System.out.println(result);
        }

    }
}
