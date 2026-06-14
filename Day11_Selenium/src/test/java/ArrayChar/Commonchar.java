package ArrayChar;

import java.util.Scanner;

public class Commonchar {

	
	public static void main(String[] args) {
			
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string");
		
		String str = sc.next();
		
		//String lowerCase = str.toLowerCase();
		
		char[] arr = { 'a', 'e', 'i', 'o', 'u' };
		
		
		for(int i=0; i<str.length(); i++)
		{
			
				for(int j=0; j<arr.length; j++) 
				{
				
					if(str.charAt(i) == arr[j]) 
					{
						
						System.out.println("Vowles are:" + str.charAt(i));
						
					}
					
				}

		}
		
	}
	
}
