package StarPatterns;

public class SquarePattern {

	public static void main(String[] args)
	{
		int size = 5;
		
		//outer loop for i=rows
		for(int i=0; i<=size; i++) 
		{
			for (int j=0; j<=size-1; j++) 
			{
				System.out.print("* ");
			}
			System.out.println(" ");
		}


	}

}
