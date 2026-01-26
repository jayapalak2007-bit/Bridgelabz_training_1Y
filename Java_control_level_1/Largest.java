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
		if(Num1>Num2&&Num1>Num3)
		{
			System.out.println("num1 is largest");
		}
		else if(Num2>Num1&&Num2>Num3)
		{
			System.out.println("num2 is largest");
		}
        else if(Num3>Num1&&Num3>Num2)
		{
			System.out.println("num3 is largest");
		}
        else		
		{
			System.out.println("num1 is not largest");
		}
		
	}
}
		