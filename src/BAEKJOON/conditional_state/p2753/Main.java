package BAEKJOON.conditional_state.p2753;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year =  sc.nextInt();
        int answer = 0;

        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) answer = 1;
        else answer = 0;

        System.out.println(answer);
        sc.close();
    }
}
