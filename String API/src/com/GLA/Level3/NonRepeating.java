package com.GLA.Level3;

import java.util.Scanner;

public class NonRepeating {

    public static char findFirstNonRepeating(String text) {

        int[] freq = new int[256];


        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            freq[ch]++;
        }


        for (int i = 0; i < text.length(); i++) {
            if (freq[text.charAt(i)] == 1) {
                return text.charAt(i);
            }
        }

        return '\0';  // if none found
    }
}

