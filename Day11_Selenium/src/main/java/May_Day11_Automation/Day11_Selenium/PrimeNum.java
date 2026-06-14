package May_Day11_Automation.Day11_Selenium;

import java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) 
	{
		System.out.println("enter a Num");
		
		for (int i=1; i<=5; i++) 
		{
			Scanner sc = new Scanner(System.in);
			int num = sc.nextInt();
			if(num % i == 0 && num % 2 !=0) 
			{
				System.out.println("Num is prime:");
				
			}
			else {
				System.out.println("Not aprime Num");
			}

		}

	}

}
