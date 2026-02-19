package com.GLA.Level2;

import java.util.Scanner;

public class Word {


    public static String[] splitText(String text) {
        int spaces = 0;
        for (int i = 0; i < text.length(); i++)
            if (text.charAt(i) == ' ')
                spaces++;

        String[] words = new String[spaces + 1];
        String word = "";
        int index = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != ' ')
                word += text.charAt(i);
            else {
                words[index++] = word;
                word = "";
            }
        }
        words[index] = word;
        return words;
    }


    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[] words = splitText(text);

        String shortest = words[0];
        String longest = words[0];

        for (int i = 0; i < words.length; i++) {
            if (findLength(words[i]) < findLength(shortest))
                shortest = words[i];

            if (findLength(words[i]) > findLength(longest))
                longest = words[i];
        }

        System.out.println("Shortest Word: " + shortest);
        System.out.println("Longest Word: " + longest);


    }
}

