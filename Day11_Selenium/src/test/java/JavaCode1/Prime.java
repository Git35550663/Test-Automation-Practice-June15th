package JavaCode1;

import java.util.Scanner;

public class Prime {

	
	public static void primeNo() 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Num");
		
		int num = sc.nextInt();
		
		boolean isPrime = true;
		for(int i=2; i<num; i++) {
			
			if(num % i == 0) 
			{
				isPrime = false;
				System.out.println("num is not prime");
				break;
			}
			else {
			System.out.println("It is a prime");	
			}
			
		}
	}
	
	
	public static void main(String[] args) 
	{
	
		Prime.primeNo();
		
	}
}
