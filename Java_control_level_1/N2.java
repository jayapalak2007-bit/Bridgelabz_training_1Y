import java.util.Scanner;
class N2
{
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
	    int n;
        int sumFor = 0;
        int sumFormula;
		System.out.print("Enter a number: ");
        n = sc.nextInt();
        if (n <= 0) 
		{
            System.out.println("Please enter a Natural Number.");
        }
		else 
		{
            for (int i = 1; i <= n; i++)
			{
                sumFor += i;
            }
            sumFormula = n * (n + 1) / 2;
            System.out.println("Sum using for loop = " + sumFor);
            System.out.println("Sum using formula = " + sumFormula);
            if (sumFor == sumFormula) 
			{
              System.out.println("Both results are equal.");
            }
			else 
			{
                System.out.println("Results are not equal.");
            }
        }
    }
}
