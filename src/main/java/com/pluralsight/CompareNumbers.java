package com.pluralsight;

public class CompareNumbers {
    public static void main(String[] args) {
        System.out.println(isPositive(5));
        System.out.println(isEven(10));
        System.out.println(isPositive(-3));
        System.out.println(isPositive(4.5));
    }
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
    public static boolean isPositive(double number) {
        return number > 0;
    }
}
