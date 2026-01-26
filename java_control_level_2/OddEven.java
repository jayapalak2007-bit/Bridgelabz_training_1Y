import java.util.Scanner;
 class OddEven 
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
		int number;
        System.out.print("Enter a number: ");
        number = sc.nextInt();
        if (number <= 0) 
		{
            System.out.println("Please enter a Natural Number.");
        } 
		else 
		{
            for (int i = 1; i <= number; i++) 
			{
                if (i % 2 == 0) 
				{
                    System.out.println(i + " is Even");
                } 
				else 
				{
                    System.out.println(i + " is Odd");
                }
            }
        }
    }
}
