package com.GLA.Level2;

import java.util.Scanner;

public class Voting {

    public static boolean canVote(int age) {
        if (age >= 18)
            return true;
        else
            return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] ages = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter age of student " + (i+1) + ": ");
            ages[i] = sc.nextInt();
        }

        System.out.println("\nAge\tCan Vote");

        for (int i = 0; i < 10; i++) {
            System.out.println(ages[i] + "\t" + canVote(ages[i]));
        }


    }
}

