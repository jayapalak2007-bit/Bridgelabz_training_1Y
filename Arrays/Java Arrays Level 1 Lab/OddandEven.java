package com.Gla1.Arrays.Java_Practice_Level1;

import java.util.Scanner;

public class OddandEven {
   public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter Natural No.: ");
       int num=sc.nextInt();
       if (num<=0){
           System.out.println("Error Please Enter Natural Number: ");
           return;
       }
       int Evensize=num/2+1;
       int Oddsize=(num+1)/2;

       int[]Even=new int[Evensize];
       int[]Odd=new int[Oddsize];

       int EvenIndex=0;
       int OddIndex=0;

       for(int i=1;i<=num;i++){
           if(i%2==0){
               Even[EvenIndex]=i;
           }
           else{
               Odd[OddIndex]=i;
           }
       }

       System.out.println("\nOdd Number");
       for(int i=0;i<Oddsize;i++){
           System.out.print(Odd[i]+" ");
       }

       System.out.println("\nEven Number");
       for(int i=0;i<Evensize;i++){
           System.out.print(Even[i]+" ");
       }
    }
}
