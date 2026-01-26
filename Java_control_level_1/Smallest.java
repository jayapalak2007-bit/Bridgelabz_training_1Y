import java.util.Scanner;
class Smallest
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("enter num1:");
		int Num1=input.nextInt();
		System.out.println("enter num2:");
		int Num2=input.nextInt();
		System.out.println("enter num3:");
		int Num3=input.nextInt();
		if(Num1<Num2&&Num1<Num3)
		{
			System.out.println("num1 is smallest");
		}
		else
		{
			System.out.println("num1 is not smallest");
		}
		
	}
}
		