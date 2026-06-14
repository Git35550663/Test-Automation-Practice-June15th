package CoutntVowels;

public class Vowels {

	
	public void Vowels() 
	{
		String name = "Shaitalini";
		
		for(int i=0; i<name.length(); i++) 
		{
		
			char ch = name.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') 
			{
				System.out.println("vowels are:" + ch);
			}
			
		}
	}
	
	
	public static void main(String[] args) {
		
		Vowels v = new Vowels();
		v.Vowels();
	}
}
