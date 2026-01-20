import java.util.Scanner;
class Student_fee
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("fee");
		int a =input.nextInt() ;
		System.out.println("discount percent");
		int b = input.nextInt() ;
		int dis=a*b/100;
		int Fee=a-dis;
		System.out.println(" Discount:"+dis);
		System.out.println(" total Discount:"+Fee);
	}
}
		