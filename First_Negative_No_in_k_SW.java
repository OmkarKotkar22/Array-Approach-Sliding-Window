/*Find First Negative Number in Every Window of Size K
For each window of size k, find the first negative number.*/

import java.util.*;
public class First_Negative_No_in_k_SW
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
	
		//enter the size of Array
		System.out.println("Enter the Size of Array: ");
		int size = sc.nextInt();

		int a[] = new int[size];

		//enter the element in array
		System.out.println("Enter the Elements in Array: ");
		for(int i = 0; i < a.length; i++)
		{
			a[i] = sc.nextInt();
		}

		//enter the sub array size
		System.out.println("Enter the size of Subarray: ");
		int k = sc.nextInt();

		//logic
		int count = 0;
		int maxCount = 0;
		for(int i = 0; i < k; i++)
		{
			if(a[i]<0)
			{
				count++;
				System.out.println("Find First Negative Number in Every Window of Size K: " + a[i]);
			}
		}

		maxCount = count;
		
		for(int i = k; i < a.length; i++)
		{
			if(a[i]<0)
			{
				count++;
				System.out.println("Find First Negative Number in Every Window of Size of Array: " + a[i]);
			}

			if(count > maxCount)
			{
				maxCount = count;
			}
		}
		System.out.println("find the first negative number: " + maxCount);
	}
}