package com.forloop;

import java.util.Scanner;

public class PrintPrimeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N value: ");
        int n = sc.nextInt();

        System.out.println("Prime Numbers from 1 to " + n + " are:");

        for (int i = 2; i <= n; i++) {
            int sum = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    sum++;
                }
            }

            if (sum == 2) {
                System.out.println(i);
            }
        }
    }
}