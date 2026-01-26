import java.util.Scanner;
class SpringSeason
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("month:");
		int month=input.nextInt();
		System.out.println("day:");
		int day=input.nextInt();
		if(month==3&&day>=20)
		{
			System.out.println("it's a SpringSeason");
		}
		else
		{
			System.out.println("Not a Spring Season");
		}
		
	}
}
		