package com.GLA.Level2;

import java.util.Scanner;

public class SplitMethod {


    public static String[] splitText(String text) {

        int spaces = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ')
                spaces++;
        }

        String[] words = new String[spaces + 1];

        int index = 0;
        String word = "";

        for (int i = 0; i < text.length(); i++) {

            if (text.charAt(i) != ' ') {
                word += text.charAt(i);
            } else {
                words[index++] = word;
                word = "";
            }
        }

        words[index] = word;

        return words;
    }


    public static boolean compareArrays(String[] a1, String[] a2) {

        if (a1.length != a2.length)
            return false;

        for (int i = 0; i < a1.length; i++) {
            if (!a1[i].equals(a2[i]))
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[] words1 = splitText(text);
        String[] words2 = text.split(" ");

        boolean result = compareArrays(words1, words2);

        System.out.println("Are both results same? " + result);


    }
}

