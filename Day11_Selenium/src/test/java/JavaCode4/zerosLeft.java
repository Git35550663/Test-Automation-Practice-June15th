package JavaCode4;

public class zerosLeft {

	public static void main(String[] args) 
	{
		int a[] = { 5,4,0,0,6,0,8,0,0 };
		
		for(int i=0; i<a.length; i++) 
		{
			for(int j=i+1; j<a.length; j++) 
			{
				if(a[i] == 0) 
				{
					
					int c = a[i];
					a[i] = a[j];
					a[j ]= c; 
				}
			}
		}
		for(int len: a) 
		{
			System.out.print(len + " ");
		}

		

	}

}
