/*Maximum Number of Vowels in a Substring of Given Length
Find the maximum number of vowels in any substring of length k.*/

import java.util.*;

public class Maximum_No_of_Vowels_in_Substring_SW 
{
	public static void main(String[] args) 
	{
		String str = "examplestring";   // input string
		int k = 3;         		              // length of substring

		int count = 0;       		// current count of vowels in window
		int maxCount = 0; 		// maximum vowels found

		// count vowels in first window
		for (int i = 0; i < k; i++)
		{
			char ch = str.charAt(i);   
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
			{
				count++;
			}
		}
		maxCount = count;  // store the result of first window

		// sliding window starts
		for (int i = k; i < str.length(); i++)
		{
			// add the new character (right side)
			char chAdd = str.charAt(i);
			if (chAdd == 'a' || chAdd == 'e' || chAdd == 'i' || chAdd == 'o' || chAdd == 'u')
			{
				count++;
			}

	        	// update maxCount
			if (count > maxCount)
			{
				maxCount = count;
			}
		}
	System.out.println("Maximum Number of Vowels in a Substring of Given Length: " + maxCount);
	}
}
