import java.util.Scanner;
class Add
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("enter First number");
		int a =input.nextInt() ;
		System.out.println("enter second number");
		int b = input.nextInt() ;
		int sum=a+b;
		System.out.println(" Addition of two Numbers:"+sum);
	}
}
		