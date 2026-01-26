import java.util.Scanner;
class countdown
{
	public static void main(String args[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number:");
		int Counter=sc.nextInt();
		if (Counter>=1)
		{
			System.out.println("counter");
			Counter--;
		}
		else
		{
			System.out.println("Non counter");
		}
	}
}