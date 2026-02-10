package com.Gla1.Arrays.Java_Practice_Level1;

import java.util.Scanner;

public class Table {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int num=sc.nextInt();
        int[] Result=new int[4];
        int index=0;
        for(int i=6;i<=9;i++){
            Result[index]=num*i;
            index++;
        }
        index=0;
        for(int i=6;i<=9;i++){
            System.out.println(num+"*"+i+"="+Result[index]);
            index++;
        }
    }
}
