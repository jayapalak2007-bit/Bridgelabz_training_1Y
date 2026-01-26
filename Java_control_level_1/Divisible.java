import java.util.Scanner;
class Divisible
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("enter number:");
		int Number=input.nextInt();
		if(Number%5==0)
		{
			System.out.println("it is divisible");
		}
		else
		{
			System.out.println("is not divisible");
		}
		
	}
}
		