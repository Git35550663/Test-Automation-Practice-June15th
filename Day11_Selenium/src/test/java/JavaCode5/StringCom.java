package JavaCode5;

public class StringCom {

	
	public void Compare() 
	{
		String first = "qwerty";
		String second = "awsedr";
		
		for(int i=0; i<first.length(); i++) 
		{
			for(int j=0; j<second.length(); j++) 
			{
				char ch = first.charAt(i);
				char ch1 = second.charAt(j);
				
				if(ch == ch1) 
				{
					System.out.println("Common char: " + ch);
				}
			}
			
		}
	}
	
	public static void main(String[] args) 
	{
		StringCom str = new StringCom();
		
		str.Compare();
	}
	
}
