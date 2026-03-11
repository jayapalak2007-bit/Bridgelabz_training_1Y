package com.GLA.Level3;

public class NumberChecker {
    public static int countDigits(int n){
        int count=0;
        while (n!=0){
            n/=10;
            count++;
        }
        return count;
    }
    public static int[]storeDigits(int n){
        int len = countDigits(n);
        int[] digits =new int[len];
        for(int i= len-1;i>=0;i--){
            digits[i]=n % 10;
            n/= 10;
        }
        return digits;
    }
    public static boolean isDuck(int[] digits){
        for(int i=1;i<digits.length;i++){
            if(digits[i]==0)
                return true;
        }
            return false;
    }
    public static boolean isArmstrong(int n){
        int len = countDigits(n);
        int temp=n;
        int sum=0;
        while (temp !=0){
            int d=temp%10;
            sum+=Math.pow(d,len);
            temp/=10;
        }
        return sum==n;
    }
    public static void main(String[] args){
        int num=153;
        int[] digits=storeDigits(num);
        System.out.println("Digitscount:"+countDigits(num));
        System.out.println("Duck number:"+isDuck(digits));
        System.out.println("Armstrong:"+isArmstrong(num));
    }
}
