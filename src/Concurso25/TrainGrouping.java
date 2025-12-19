package Concurso25;

import java.util.Scanner;

public class TrainGrouping {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        Scanner sc = new Scanner("3\n" +
                "3 2 1\n" +
                "3\n" +
                "2 1 3");

        while (sc.hasNextInt()) {
            int repeat = sc.nextInt();
            int[] trains = new int[repeat];
            for (int i = 0; i < repeat; i++) {
                trains[i] = sc.nextInt();
            }

            int group = 1;
            int minSpeed = trains[0];
            for (int i = 1; i < repeat; i++) {
                if (trains[i] > minSpeed) {
                    group++;
                    minSpeed = trains[i];
                }
            }
            System.out.println(group);
        }
    }
}
