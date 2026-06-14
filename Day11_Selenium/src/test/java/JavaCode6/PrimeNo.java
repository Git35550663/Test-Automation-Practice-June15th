package JavaCode6;

import java.util.Scanner;

public class PrimeNo {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a num");
		int num = sc.nextInt();
	
		boolean isPrime = true;
		for(int i=2; i<=50; i++) 
		{
			
			if(num % i == 0) 
			{
				isPrime = false;
				
				break;
			}

		}
		if(isPrime) {
			System.out.println("Prime no");
		}
		else {
			System.out.println("Not a prime");
		}
	
	}

}
