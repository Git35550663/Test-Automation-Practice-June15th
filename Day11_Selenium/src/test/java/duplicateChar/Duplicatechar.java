package duplicateChar;

public class Duplicatechar {

	public static void main(String[] args) 
	{
	
		String s1 = "Selenium";
		
		int len = s1.length();
		
		for(int i=0; i<s1.length(); i++) {
			
			for( int j=i+1; j<s1.length(); j++) 
			{
				if(s1.charAt(i) == s1.charAt(j)) 
				{
				
					System.out.println("duplicate char are:" + s1.charAt(i));
					
				}
				
			}
		}

	}

}
