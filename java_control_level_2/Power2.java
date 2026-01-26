import java.util.Scanner;
 class Power
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        long result = 1;
        int counter = 0;
        System.out.print("Enter the number: ");
        int number = sc.nextInt();
        System.out.print("Enter the power: ");
        int power = sc.nextInt();
        while (counter < power) 
		{
            result = result * number;
            counter++;
        }

        System.out.println(number + " raised to the power " + power + " is: " + result);
    }
}
