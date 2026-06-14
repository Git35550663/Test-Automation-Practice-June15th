package May_Day11_Automation.Day11_Selenium;

public class Palindrome {

	public static void main(String[] args) 
	{
		String word = "malayalam";
		
		String palindrome = word;
		String rev = "";
		
		for (int i = word.length() - 1; i>=0; i--) 
		{
			rev = rev + word.charAt(i);
		}
		
		if(rev.equals(palindrome)) 
		{
			System.out.println("it is a palindrome");
		}
		else 
		{
			System.out.println("Not a palindrome");
		}
	}

}
