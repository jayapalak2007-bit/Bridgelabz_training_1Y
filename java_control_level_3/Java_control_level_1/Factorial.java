import java.util.Scanner;
 class Factorial
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
		int n;
        long factorial = 1;
        System.out.print("Enter an integer: ");
        n = sc.nextInt();       
        if (n < 0) 
		{
            System.out.println("Factorial is not defined for negative numbers.");
        } 
		else 
		{
            int i = 1;
            while (i <= n) 
			{
                factorial = factorial * i;
                i++;
            }
            System.out.println("Factorial of " + n + " is = " + factorial);
        }
    }
}
