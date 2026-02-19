package com.GLA.Level3;

import java.util.Scanner;

public class Loop {


    public static String[] findFrequency(String text) {

        char[] chars = text.toCharArray();
        int n = chars.length;

        int[] freq = new int[n];   // frequency array

        for (int i = 0; i < n; i++) {

            if (chars[i] == '0')   // already counted
                continue;

            freq[i] = 1;

            for (int j = i + 1; j < n; j++) {

                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0';
                }
            }
        }


        int count = 0;
        for (int i = 0; i < n; i++) {
            if (chars[i] != '0')
                count++;
        }

        String[] result = new String[count];

        int index = 0;

        for (int i = 0; i < n; i++) {
            if (chars[i] != '0') {
                result[index++] = chars[i] + " -> " + freq[i];
            }
        }

        return result;
    }
}

