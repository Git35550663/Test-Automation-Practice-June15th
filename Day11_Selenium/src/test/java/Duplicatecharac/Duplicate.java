package Duplicatecharac;

public class Duplicate {

	public static void main(String[] args) 
	{
		int[] a = { 2, 5, 1, 3,5, 2, 1 };
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++) 
			{
			
				if(a[i] == a[j]) 
				{
					System.out.println("duplicate are:" + a[i]);
				}
				
			}
		}

	}

}
