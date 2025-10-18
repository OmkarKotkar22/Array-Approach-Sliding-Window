/*Find Max Average of Subarray of Size K
Find the maximum average of any subarray of size k.*/


import java.util.*;
public class Max_Avg_of_Subarray_of_Size_K_SW
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);

		//enter the size of array
		System.out.println("Enter the Size of Array: ");
		int size = sc.nextInt();

		int a[] = new int[size];

		//enter the element in array
		System.out.println("Enter the Elements in array: ");
		for(int i = 0; i < a.length; i++)
		{
			a[i] = sc.nextInt();
		}

		//sub array size
		System.out.println("Enter the Size of Sub Array: ");
		int k = sc.nextInt();

		//logic
		int sum = 0;
		for(int i = 0; i < k; i++)
		{
			sum = sum + a[i];
		}

		int maxSum = sum;

		for(int i = 0; i < a.length-k; i++)
		{		
			sum = sum - a[i] + a[i+k]; 

			if (sum > maxSum) 
			{
        			maxSum = sum;
			}
		}
		
		double avg = (double)maxSum / k;

		System.out.println("Max Average of Subarray of Size K: " + avg);
	}
}


