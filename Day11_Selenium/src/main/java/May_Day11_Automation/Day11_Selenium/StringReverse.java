package May_Day11_Automation.Day11_Selenium;

import java.util.Scanner;

public class StringReverse {

	public static void main(String[] args) 
	{
		System.out.println("Enter a String");
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		
		int len = name.length();
		
		String rev = "";
		for (int i = len-1; i>=0; i--) 
		{
			rev = rev + name.charAt(i);
		}
		System.out.println("Reverse of String is:" + rev);
		

	}

}
