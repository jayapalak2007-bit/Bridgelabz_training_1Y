import java.util.Scanner;
 class Friends 
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Anshika's age: ");
        int ageA = sc.nextInt();
        System.out.print("Enter priya's age: ");
        int ageP = sc.nextInt();
        System.out.print("Enter janvi's age: ");
        int ageJ= sc.nextInt();
        System.out.print("Enter Anshika's height: ");
        int heightA = sc.nextInt();
        System.out.print("Enter priya's height: ");
        int heightP = sc.nextInt();
        System.out.print("Enter janvi's height: ");
        int heightJ = sc.nextInt();
        if (ageA < ageP && ageA < ageJ) 
		{
            System.out.println("Anshika is the youngest.");
        }
		else if (ageP< ageJ) 
		{
            System.out.println("priya is the youngest.");
        } 
		else 
		{
            System.out.println("janvi is the youngest.");
        }
        if (heightA > heightP && heightA > heightJ) 
		{
            System.out.println("Anshika is the tallest.");
        } 
		else if (heightP> heightJ) 
		{
            System.out.println("priya is the tallest.");
        }
		else
		{
            System.out.println("janvi is the tallest.");
        }
    }
}
