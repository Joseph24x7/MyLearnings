package com.mylearnings.java.datastructures.math;

import java.util.Arrays;

public class FirstKPerfectNumbers {

    static void main() {
        System.out.println(Arrays.toString(findKPerfectNumbers(3)));
    }

    private static long[] findKPerfectNumbers(int k) {

        long[] arr = new long[k];
        int r = 0;
        int num = 2;

        while (r < k) { // 3
            int factorSum = 1;
            int max = num;
            for (int i = 2; i < max; i++) {
                if (num % i == 0) { // 3 * 7
                    factorSum += i + (num / i);
                }
                max = (num / i);
            }
            if (factorSum == num) {
                arr[r] = num;
                r++;
            }
            num++;
        }
        return arr;
    }


}
