package com.Gla1.Arrays.Java_Practice_Level1;

import java.util.Scanner;

public class Factors {
   public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int num= sc.nextInt();
       int maxFactor=10;
       int[]Factors=new int[maxFactor];
       int Index=0;
       for(int i=1;i<=num;i++){
           if(num%i==0){
               if(Index==maxFactor){
                  int Size= maxFactor*=2;
                   int[] temp=new int[Size];
                   for(int j=0;j<maxFactor;j++){
                       temp[j]=Factors[j];
                   }
                   Factors=temp;
                   maxFactor=Size;
               }
               Factors[Index]=i;

           }
           System.out.println("\nFactors of "+num+" are: ");
           for(i = 0; i<Index; i++){
               System.out.println(Factors[i]+" ");
           }
       }
    }
}
