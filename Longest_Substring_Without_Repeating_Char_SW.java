/*Longest Substring Without Repeating Characters
Return the length of the longest substring with all unique characters.*/


import java.util.*;
public class Longest_Substring_Without_Repeating_Char_SW
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);

		// enter the string
		System.out.println("Enter the String: ");
		String str = sc.next();   
		
		//String str = "aabcbafd";
		
		int n = str.length();
		int start = 0;			//starting
   		int freq[] = new int[127];	//frequency of characters (ASCII)
		int length = 0;			//length 

		//logic
		for(int i = 0; i < n; i++)
		{
			char ch = str.charAt(i);
			freq[ch]++;
		
			while(freq[ch] > 1)
			{
				char leftstr = str.charAt(start);
				freq[leftstr]--;
				start++;
			}

			int currLength = i - start + 1;
			
			if(currLength > length)
			{
				length = currLength;
			}
		}

		System.out.println("longest substring with all unique characters: " + length);
	}
}