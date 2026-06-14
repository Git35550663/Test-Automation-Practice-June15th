package JavaCode3;

public class Zeros {

	public void zeroSeries() 
	{
		int[] a = { 2,0,1,5,6,0,0,4,8,9 };
		
		for(int i=0; i<a.length; i++) 
		{
			for(int j=i+1; j<a.length; j++)
			{
					
				if(a[i] !=0) 
				{
					
					int t = a[i];
					a[i] =a[j];
					a[j] = t;
				
				}
				
			}
		}
		
		for(int num: a) 
		{
			System.out.print(num + " ");
		}

	}
	
	public static void main(String[] args) 
	{
		Zeros z = new Zeros();
		z.zeroSeries();
	}
	
}
