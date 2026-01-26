import java.util.Scanner;
 class Armstrong 
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        int count = 0;
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if (number == 0) 
		{
            count = 1;
        } else 
		{
            while (number != 0)
			{
                number = number / 10;
                count++;
            }
        }

        System.out.println("Number of digits = " + count);

        
    }
}
