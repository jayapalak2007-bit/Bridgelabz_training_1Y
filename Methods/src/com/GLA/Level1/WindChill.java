package com.GLA.Level1;

import java.util.Scanner;

public class WindChill {
    public static double find(double t, double w){
        return 35.74+0.6215*t+(0.4275*t-35.75)*Math.pow(w,0.16);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Temperature: ");
        double t = sc.nextDouble();
        System.out.println("Windspeed: ");
        double w = sc.nextDouble();
        System.out.println("WindChill: "+find(t,w));
    }
}
