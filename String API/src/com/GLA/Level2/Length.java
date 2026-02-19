package com.GLA.Level2;

import java.util.Scanner;

public class Length {


    public static int findLength(String str) {
        int count = 0;

        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {

        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();   // as given in hint

        int length1 = findLength(text);
        int length2 = text.length();

        System.out.println("Length without length: " + length1);
        System.out.println("Length using length: " + length2);


    }
}

