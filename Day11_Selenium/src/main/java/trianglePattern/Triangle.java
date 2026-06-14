package trianglePattern;

public class Triangle {

	public static void main(String[] args) 
	{
		String a = ("Automation"); // new object
		String b = new String ("Automation"); // new object
		
//		String third = String.valueOf(first.equals(second));
//		
//		System.out.println(third);
//		
//		
//		
//		if(first == second) 
//		{
//			System.out.println("they are equal");
//		}
//		else {
//			System.out.println("they are not equal");
//		}
				
		// in string == operator means same pool object 
		if(a == b) 
		{
			System.out.println("True");
		}
		else {
			System.out.println("False"); // False
		}
		
		
		if(a.equals(b)) 
		{
			System.out.println("equal");
		}
		else {
			System.out.println("Not equal"); // output will be equal
		}
		
		//Toyota car starting at the sppeed of 80 
		// Honda, Speed cannot be negative
		//Finally block = CheckSpeed() finished
	}

}
