package com.mylearnings.java.datastructures.greedy;

import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.PriorityQueue;

public class MinimumSum {

    static void main() {

        // nums = [10, 20, 7], k = 4

        System.out.println(findMinimumSum(new int[] {2, 3}, 1));

    }

    private static Integer findMinimumSum(int[] arr, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int num : arr) {
            pq.add(num);
        }

        // 2, 2

        while(k > 0) {
            int d = (int) Math.ceil(Double.valueOf(pq.poll()) / 2d); // 2
            pq.add(d);
            k--;
        }

        int sum = 0;
        for(int q : pq) {
            sum += q;
        }

        return sum;

    }


}
