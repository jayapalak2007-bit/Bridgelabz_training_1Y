import java.util.Scanner;
class Vote
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("enter age:");
		int a=input.nextInt();
		if(a>=18)
		{
			System.out.println("vote,yes");
		}
		else
		{
			System.out.println("vote,note");
		}
		
	}
}
		