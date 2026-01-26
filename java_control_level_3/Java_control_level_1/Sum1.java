import java.util.Scanner;
class Sum
{
	public static void main(String args[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter No.:");
		double total=0.0;
		double num;
		System.out.println("Enter Numbers");
		while (true)
		{
			num=sc.nextDouble();
			if(num==0)
			{
			break;
			}	
			total=total+num;
		}
		System.out.println("total sum"+total);
	}
}