package com.GLA.Level3;

import java.util.Scanner;

public class Frequency2 {


    public static char[] uniqueCharacters(String text) {

        char[] unique = new char[text.length()];
        int index = 0;

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (ch == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                unique[index++] = ch;
            }
        }

        return unique;
    }


    public static String[][] findFrequency(String text) {

        char[] unique = uniqueCharacters(text);
        int[] freq = new int[256];

        for (int i = 0; i < text.length(); i++)
            freq[text.charAt(i)]++;

        int count = 0;
        for (int i = 0; i < unique.length; i++)
            if (unique[i] != '\0')
                count++;

        String[][] result = new String[count][2];

        int index = 0;

        for (int i = 0; i < unique.length; i++) {
            if (unique[i] != '\0') {
                result[index][0] = String.valueOf(unique[i]);
                result[index][1] = String.valueOf(freq[unique[i]]);
                index++;
            }
        }

        return result;
    }
}

