import java.util.Scanner;
 class Greatest2 
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        int greatest= 1;
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if (number <= 1) 
		{
            System.out.println("Please enter a number greater than 1.");
        }
		else
		{
            int counter = number - 1;
            while (counter >= 1) 
			{
                if (number % counter == 0) 
				{
                    greatest = counter;
                    break;
                }
                counter--;
            }
            System.out.println("Greatest factor of " + number + " besides itself is: " + greatest);
		}
	}
 }
