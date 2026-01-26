import java.util.Scanner;
 class Multiples 
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if (number <= 0 || number >= 100) 
		{
            System.out.println("Please enter a positive number less than 100.");
        }
		else 
		{
            System.out.println("Multiples of " + number + " below 100 are:");
            int counter = 99;  
            while (counter > 0) 
			{
                if (counter % number == 0) 
				{
                    System.out.println(counter);
                }
                counter--;
            }
        }
    }
}
