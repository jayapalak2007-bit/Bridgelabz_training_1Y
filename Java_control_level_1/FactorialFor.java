import java.util.Scanner;
 class FactorialFor 
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
		int n;
        long factorial = 1;
        System.out.print("Enter an integer: ");
        n = sc.nextInt();
        if (n <= 0) 
		{
            System.out.println("Please enter a Natural Number.");
        } else 
		{
            for (int i = 1; i <= n; i++) 
			{
                factorial = factorial * i;
            }

            System.out.println("Factorial of " + n + " is = " + factorial);
        }
    }
}
