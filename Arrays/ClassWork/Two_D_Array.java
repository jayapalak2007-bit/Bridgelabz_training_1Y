import java.util.*;
import java.util.Arrays;
class Two_D_Array
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int arr2[][]={{1,2,3},{4,5,6},{7,8,9}};
		int rows=arr2.length;
		int col=arr2[0].length;
		for(int i=0;i<rows;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr2[i][j]+" ");
			}
			System.out.println();
		}
	}
}
