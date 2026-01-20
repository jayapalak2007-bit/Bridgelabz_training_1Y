import java.util.Scanner;
class calculator
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("height:");
		int h =input.nextInt() ;
		System.out.println("base:");
		int b = input.nextInt() ;
        double area= b*h*0.5;
		System.out.println(" area of triangle:"+area);
		
	}
}
		