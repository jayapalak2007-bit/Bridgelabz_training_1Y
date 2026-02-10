package com.Gla1.Arrays.Java_Practice_Level1;

import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        double[] height=new double[11];
        double sum=0;
        for(int i=0;i< height.length;i++){
            System.out.println("Enter Number");
            height[i]= sc.nextDouble();
            sum+=height[i];
        }
        double mean=sum/ height.length;
        System.out.println("mean height= "+mean);
    }
}
