package com.GLA.Level2;

import java.util.Scanner;

public class SumOfNatural {
    public static int sum(int n){
        if (n==1) {
            return n + sum(n - 1);
        }
        return n;
    }
    public static int formulasum(int n){
        return n*(n+1)/2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        System.out.println("Recursion Sum"+sum(n));
        System.out.println("Formula Sum"+formulasum(n));
    }
}
