package Concurso25;

import java.util.Scanner;
import java.util.TreeMap;

public class TrainBurro {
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
        while (true) {
            first = sc.nextInt();

            if (first == 0) {
                break;
            }

            int[] train = new int[first - 1];
            int[] donkey = new int[first - 1];
            //fill train and donkey
            for (int i = 0; i < first - 1; i++) {
                train[i] = sc.nextInt();
            }
            for (int i = 0; i < first - 1; i++) {
                donkey[i] = sc.nextInt();
            }


            int result = 0;

            //1. create prefix array
            int[] prefixArr = new int[first];
            prefixArr[0] = 0; //first index is sum of 0 elements
            for (int i = 1; i < first; i++) {
                prefixArr[i] = prefixArr[i-1] + (donkey[i-1] - train[i-1]);
            }

            //2. compare prefix array
            for (int j = 1; j < first; j++) {
                for (int i = 0; i < j; i++) {
                    if (prefixArr[i] > prefixArr[j]) {
                        result++;
                    }
                }
            }

            //2. (or) use TreeMap to compare
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            treeMap.put(0, 0); //first index is sum of 0 elements
            for (int i = 0; i < first; i++) {
                int cur = prefixArr[i];

                for (int count : treeMap.tailMap(cur+1).values()) { //how many are bigger than cur?
                    result += count;
                }

                treeMap.put(cur, treeMap.getOrDefault(cur, 0)+1);
            }
            System.out.println(result);
        }

    }
}
