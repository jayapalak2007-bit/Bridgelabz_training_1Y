import java.util.Scanner;
public class Prime 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean Prime = true;
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if (number <= 1) 
		{
             Prime = false;
        } 
		else 
		{
            for (int i = 2; i <= number / 2; i++) 
			{
                if (number % i == 0) 
				{
                    Prime = false;
                    break;
                }
            }
        }

        if (Prime) 
		{
            System.out.println(number + " is a Prime Number.");
        }
		else 
		{
            System.out.println(number + " is not a Prime Number.");
        }
    }
}
