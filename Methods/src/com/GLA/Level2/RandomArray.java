package com.GLA.Level2;

public class RandomArray {

    public static int[] generate4DigitRandomArray(int size){

        int[] arr=new int[size];

        for(int i=0;i<size;i++)
            arr[i]=1000+(int)(Math.random()*9000);

        return arr;
    }

    public static void findAverageMinMax(int[] arr){

        int min=arr[0],max=arr[0],sum=0;

        for(int x:arr){

            if(x<min) min=x;
            if(x>max) max=x;

            sum+=x;
        }

        double avg=(double)sum/arr.length;

        System.out.println("Average="+avg);
        System.out.println("Min="+min);
        System.out.println("Max="+max);
    }

    public static void main(String[] args){

        int[] arr=generate4DigitRandomArray(5);

        for(int x:arr)
            System.out.println(x);

        findAverageMinMax(arr);
    }
}