import java.util.Scanner;
class calculator
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("number one:");
		int a =input.nextInt() ;
		System.out.println("number two");
		int b = input.nextInt() ;
		int add=a+b;
		int sub=a-b;
		int div=a/b;
		int mul=a*b;
		System.out.println(" addition:"+add);
		System.out.println(" subtraction:"+sub);
	    System.out.println(" division:"+div);
		System.out.println(" multiplication:"+mul);
	}
}
		