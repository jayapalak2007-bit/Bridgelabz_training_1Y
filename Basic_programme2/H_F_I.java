import java.util.Scanner;
class H_H_I
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("height");
		int H =input.nextInt();
		double I=H*2.54;
		double F=I*12;
		System.out.println(" in inches:"+I);
		System.out.println(" In feet:"+F);
	}
}
		