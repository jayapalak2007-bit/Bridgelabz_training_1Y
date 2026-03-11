package com.GLA.Level3;
import java.util.Scanner;

public class FactorArray {
    public static int[] getFactors(int n) {

            int count = 0;

            for (int i = 1; i <= n; i++)
                if (n % i == 0)
                    count++;

            int[] factors = new int[count];
            int index = 0;

            for (int i = 1; i <= n; i++)
                if (n % i == 0)
                    factors[index++] = i;

            return factors;
        }

        public static int sumFactors(int[] f) {

            int sum = 0;
            for (int x : f)
                sum += x;

            return sum;
        }

        public static int productFactors(int[] f) {

            int product = 1;

            for (int x : f)
                product *= x;

            return product;
        }

        public static int cubeProduct(int[] f) {

            int product = 1;

            for (int x : f)
                product *= Math.pow(x, 3);

            return product;
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number: ");
            int num = sc.nextInt();

            int[] factors = getFactors(num);

            System.out.print("Factors: ");
            for (int x : factors)
                System.out.print(x + " ");

            System.out.println("\nSum: " + sumFactors(factors));
            System.out.println("Product: " + productFactors(factors));
            System.out.println("Cube Product: " + cubeProduct(factors));
        }
    }

