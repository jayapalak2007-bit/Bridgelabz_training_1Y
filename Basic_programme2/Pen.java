import java.util.Scanner;
class Pen
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("no.of pens");
		int a =input.nextInt() ;
		System.out.println("no.of students");
		int b = input.nextInt() ;
		int Q=a/b;
		int R=a-(b*Q);
		System.out.println(" Quotient:"+Q);
		System.out.println(" Reminder:"+R);
	}
}
		

