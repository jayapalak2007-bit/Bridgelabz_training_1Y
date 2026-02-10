package com.Gla1.Arrays.Java_Practice_Level1;

import java.util.Scanner;

public class ValueArray {
   public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       double arr[]=new double[10];
       double total=0.0;
       int index=0;
       while(true){
           System.out.print("Enter Number: ");
           double num= sc.nextDouble();
           if(num<=0){
               break;
           }
           arr[index]=num;
           index++;
           if(index==10){
               break;
           }
       }
        for(int i=0;i<index;i++){
            total+=arr[i];
            System.out.println("value: "+arr[i]);
        }
       System.out.println("Total Sum: "+total);
    }
}
