package com.mylearnings.java.datastructures.stack;

public class ScoreOfParentheses {

    public static int scoreOfParentheses(String s) {

        int depth = 0;
        int score = 0;

        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '(') { // ((
                depth++;
            } else {
                depth--; // )
                if (s.charAt(i - 1) == '(') { // ()
                    score = score + (int) Math.pow(2, depth);
                }
            }
        }

        return score;

    }

    static void main() {
        System.out.println(scoreOfParentheses("(()(()))"));
    }
}
