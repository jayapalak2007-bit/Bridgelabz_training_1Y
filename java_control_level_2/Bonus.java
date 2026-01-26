import java.util.Scanner;
class Bonus 
{
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        double bonus = 0;
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter years of service: ");
        int years = sc.nextInt();
        if (years > 5) 
		{
            bonus = salary * 0.05;
            System.out.println("Bonus Amount = " + bonus);
        } 
		else 
		{
            System.out.println("No bonus (Service is 5 years or less).");
        }
    }
}
