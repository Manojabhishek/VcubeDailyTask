package com.dsa;

public class SumAvg {

    public static void main(String[] args) {

        int[] numbers = {1, 2, 0, -1, 3, 4, 5, 6, 99, 7, 8};

        int sum = 0;
        int avg = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

        avg = sum / numbers.length;

        System.out.println("Sum : " + sum);
        System.out.println("Average : " + avg);
    }
}