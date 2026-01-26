import java.util.Scanner;
class P_N_Z
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("enter number:");
		int n=input.nextInt();
		if(n>0)
		{
			System.out.println("n is positive");
		}
		else if(n<0)
		{
			System.out.println("n is negative");
		}
		else
		{
			System.out.println("n is zero");
		}	
	}
}
		