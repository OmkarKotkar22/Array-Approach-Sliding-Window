/*Number of Subarrays of Size K with Average Greater Than Threshold
Count how many subarrays of size k have an average greater than a given threshold.*/

import java.util.*;
public class No_of_Subarray_Size_k_Avg_GT_Threshold_SW
{
	public static void main(String x[])
	{
		int a[] = {2, 1, 3, 5, 4};
		int k = 2, threshold = 3, count=0, sum = 0;
		for(int i = 0; i < k; i++)
		{
			sum = sum+a[i];
		}

		for(int i = 0; i < a.length; i++)
		{
			if(i+k < a.length)
			{
				sum = sum - a[i] + a[i + k];
				if((sum/k) > threshold)
				{
					count++;
				} 
			}
		}
		
		System.out.println("Number of Subarrays of Size K with Average Greater Than Threshold: " + count);
	}
}