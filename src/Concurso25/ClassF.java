package Concurso25;

import java.util.Scanner;

public class ClassF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int repeat = sc.nextInt();
        for (int i = 0; i < repeat; i++) {
            int[] costs = new int[6];

            for (int l = 0; l < 6; l++) {
                costs[l] = sc.nextInt();
            }

            int result = costs[0] * costs[1] * costs[2] - (costs[1]*costs[3]*2) - costs[4] - costs[5];
            System.out.println(result);
        }


    }
}
