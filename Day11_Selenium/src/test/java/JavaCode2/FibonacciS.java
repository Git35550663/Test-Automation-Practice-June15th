package JavaCode2;

public class FibonacciS {

	public void FiboS() 
	{
		int a = 1;
		int b= 2;
		
		int c;
		
		for(int i=0; i<=5; i++) 
		{
			
			c = a+b;
			
			System.out.print(c + " ");
			
			a=b;
			b=c;
		}
		
		
	}
	
	public static void main(String[] args) 
	{
		FibonacciS f = new FibonacciS();
		f.FiboS();
	}
	
}
