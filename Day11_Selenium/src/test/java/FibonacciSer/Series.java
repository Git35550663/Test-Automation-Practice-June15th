package FibonacciSer;

public class Series {

	public static void main(String[] args) 
	{
		int a = 5;
		int b = 3;
		
		int c;
		
		for(int i=0; i<=6; i++) 
		{
			c = a+b;
			
			a = b;
			b = c;
			
			System.out.print(c + " ");
		}


	}

}
