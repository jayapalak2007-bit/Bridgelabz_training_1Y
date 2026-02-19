package com.GLA.Level2;

import java.util.Scanner;

public class Trim {


    public static int[] findIndexes(String text) {

        int start = 0;
        int end = text.length() - 1;


        while (text.charAt(start) == ' ') {
            start++;
        }


        while (text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }


    public static String createSubstring(String text, int start, int end) {

        String result = "";

        for (int i = start; i <= end; i++) {
            result += text.charAt(i);
        }

        return result;
    }


    public static boolean compareStrings(String s1, String s2) {

        if (s1.length() != s2.length())
            return false;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i))
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text with spaces: ");
        String text = sc.nextLine();

        int[] indexes = findIndexes(text);

        String trimmed1 = createSubstring(text, indexes[0], indexes[1]);


        String trimmed2 = text.trim();

        System.out.println("Trim using charAt(): '" + trimmed1 + "'");
        System.out.println("Trim using trim(): '" + trimmed2 + "'");

        boolean result = compareStrings(trimmed1, trimmed2);

        System.out.println("Are both results same? " + result);


    }
}

