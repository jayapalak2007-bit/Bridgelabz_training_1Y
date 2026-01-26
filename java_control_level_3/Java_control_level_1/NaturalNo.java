import java.util.Scanner;
class NaturalNo
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("enter number:");
		int n=input.nextInt();
		if(n>=0)
		{
			System.out.println("sum of "+n+"Natural no. is "+(n*(n+1)/2));
		}
		else
		{
			System.out.println("it is not a Natural no.");
		}
		
	}
}
		