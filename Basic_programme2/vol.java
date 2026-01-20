import java.util.Scanner;
class vol
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("radius");
		int a =input.nextInt() ;
		System.out.println("pi");
		double pi = input.nextDouble() ;
		double vol=(4/3)*pi*a*a*a;
		double miles=vol*0.2399;
		System.out.println(" vol of earth:"+vol);
		System.out.println("miles"+miles);
	}
}
		