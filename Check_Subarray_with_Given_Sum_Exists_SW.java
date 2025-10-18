/*Check if Subarray with Given Sum Exists
For a given sum, check if there’s a subarray with that sum using sliding window.*/

import java.util.*;
public class Check_Subarray_with_Given_Sum_Exists_SW
{
	public static void main(String x[ ])
	{
		Scanner sc = new Scanner(System.in);
		
		//enter the size of array
		System.out.println("Enter the Size of Array: ");
		int size = sc.nextInt();

		int a[] = new int[size];

		//Enter the Value in Array
		System.out.println("Enter the Values in Array: ");
		for(int i = 0; i < a.length; i++)
		{
			a[i] = sc.nextInt();
		}

		//enter the size of sub array
		System.out.println("Enter the Sum of Sub Array: ");
		int k = sc.nextInt();

		//Display the  Array
		System.out.println("Enter the Values in Array: ");
		System.out.print("[");
		for(int i = 0; i < a.length; i++)
		{
			System.out.print(a[i]+ ",");
		}
		System.out.println("]");

		//logic
		int j = 0;
		int sum = 0;
		for(int i = 0; i < a.length; i++)
		{
			sum += a[i];
			while(sum > k && j < i)
			{
				sum -= a[j];
				j++;
			}

			if(sum == k)
			{
				System.out.println("Sub Array: ");
				for(int l = j; l <= i; l++)
				{
					System.out.print(a[l] + " ");
				}
				break;
			}
		}
	}
}