import java.util.*;
class Bonus{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int max=10;
		double[]salary=new double[max];
		double[]years=new double[max];
		double[]bonus=new double[max];
		double[]newSalary=new double[max];
		double TotalBonus=0;
		double OldSalary=0;
		double NewSalary=0;
		int i=0;
		while(i<max){
			System.out.println("Enter The Salary: "+i);
			salary[i]=sc.nextDouble();
			System.out.println("Enter The Years Of Service: ");
			years[i]=sc.nextDouble();
			if (salary[i]<=0||years[i]<0){
				System.out.println("Invalid Input");
				continue;
			}
			i++;
		}
		for(i=0;i<max;i++){
			if(years[i]>5)
				bonus[i]=salary[i]*0.05;
		
				else
					bonus[i]=salary[i]*0.02;
				newSalary[i]=salary[i]+bonus[i];
				TotalBonus+=bonus[i];
				OldSalary+=salary[i];
				NewSalary+=newSalary[i];
			}
			System.out.println("\nTotal Bonus Paid"+TotalBonus);
			System.out.println("\nTotal Old Salary"+OldSalary);
			System.out.println("\nTotal New Salary"+NewSalary);
		}
	}

				

	
