import java.util.Scanner;
class Greatest 
{
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        int greatest = 1;
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if (number <= 1) 
		{
            System.out.println(" enter a number greater than 1.");
        } 
		else 
		{
            for (int i = number - 1; i >= 1; i--) 
			{
                if (number % i == 0)
				{
                    greatest = i;
                    break;
                }
            }

            System.out.println("Greatest factor of " + number + " besides itself is: " + greatest);
        }
    }
}
