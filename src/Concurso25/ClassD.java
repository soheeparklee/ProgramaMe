package Concurso25;

import java.util.Scanner;

public class ClassD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int repeat = sc.nextInt();
        for (int i = 0; i < repeat; i++) {
            int[] tickets = new int[4];
            for (int j = 0; j < 4; j++) {
                 tickets[j] = sc.nextInt();
            }

            int total = tickets[0] * 12 + tickets[1]*9 + (tickets[2]*12 + tickets[2]*6) + tickets[3]* 12;

            int pound = total / 240;
            int resto1 = total - pound*240;
            int chilling = resto1 / 12;
            int pennies = resto1 % 12;

            System.out.println(pound + " " + chilling + " "+ pennies);

        }
    }
}
