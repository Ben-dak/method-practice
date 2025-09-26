package com.pluralsight;

public class Format {
    public static void main(String[] args) {
        // Directly inside System.out.println()
        System.out.println(formatName("Bob", "Smith"));
    }
    public static String formatName(String first, String last) {
        return last + ", " + first;
    }
}
