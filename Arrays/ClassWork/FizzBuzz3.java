import java.util.*;
class FizzBuzz3
{
	public static void main(String...args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a number");
		int num=sc.nextInt();
		if(num<=0){
			System.out.println("invalid");
			return;
		}
		String result[]=new String[num];
		for(int i=1;i<num;i++)
		{
			if (i%3==0&& i%5==0)
			{
			result[i]="FizzBuzz";
			}
			else if(i%3==0)
			{
				result[i]="Fizz";
			}
			else if(i%5==0)
			{
				result[i]="Buzz";
			}
				else
				{					
				  result[i]=String.valueOf(i);
		    	}
	    }
		System.out.print(Arrays.toString(result));
	}
}		