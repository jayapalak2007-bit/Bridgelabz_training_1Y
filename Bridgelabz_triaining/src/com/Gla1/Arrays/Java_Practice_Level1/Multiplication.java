package com.Gla1.Arrays.Java_Practice_Level1;

import java.util.Scanner;

public class Multiplication {
    public static void main(String...args)
    {
        Scanner sc = new Scanner(System.in);
        int table[] = new int[10];
        System.out.print("Enter a number");
        int num=sc.nextInt();
        for(int i=0;i<10;i++)
        {
            table[i]=num*(i);
        }
        for(int i=0;i<10;i++)
        {
            System.out.println(num+"*"+(i)+"="+table[i]);
        }
    }
}


