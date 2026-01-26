import java.util.Scanner;
class Factors 
{
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        int i = 1;
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if (number <= 0) 
		{
            System.out.println("Please enter a positive integer.");
        }
		else 
		{
            System.out.println("Factors of " + number + " are:");
            while (i <= number) 
			{
                if (number % i == 0) 
				{
                    System.out.println(i);
                }
                i++;
            }
        }
    }
}
