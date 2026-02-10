import java.util.*;
class Dimension
{
	public static void main(String...args)
	{
		Scanner sc=new Scanner(System.in);
		int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
		int row=arr.length;
		int col=arr[0].length;
		int oneD[]=new int[row*col];
		int index=0;
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				oneD[index]=arr[i][j];
				index++;
			}
		}
		System.out.print(Arrays.toString(oneD));
	}
}