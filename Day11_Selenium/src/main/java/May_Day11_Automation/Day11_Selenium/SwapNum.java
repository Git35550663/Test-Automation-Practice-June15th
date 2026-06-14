package May_Day11_Automation.Day11_Selenium;

public class SwapNum {

	public static void main(String[] args) 
	{
		int a= 5;
		int b= 6;
		
		int c;
		
		System.out.println("a: " + a + "  b" + b);
		
		System.out.println("after swapping num");
		
		a=a+b;
		b = a-b;
		a = a-b;
		
	
		
		System.out.println("a:" + a + "b:" + b) ;
		
	}

}
