import java.util.Scanner;
class profit_loss
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Cost price");
		int cp =input.nextInt() ;
		System.out.println("selling price");
		int sp = input.nextInt() ;
		int profit=sp-cp;
		System.out.println(" profit is:"+profit);
	}
}
		

