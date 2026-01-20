import java.util.Scanner;
class Sam
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Maths");
		int a =input.nextInt() ;
		System.out.println("physics");
		int b = input.nextInt() ;
		System.out.println("chemistry");
		int c = input.nextInt();
		int Ave=a+b+c/3;
		System.out.println(" Average:"+Ave);
	}
}
		