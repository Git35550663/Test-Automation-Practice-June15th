package array2;

public class sortArray {

	public static void main(String[] args) 
	{
		char a[] = { 'a', 'b', 'c', 'e' };

		for(int i=0; i<a.length; i++) 
		{
			if(a[i] - a[i+1] == 2) 
			{
				System.out.println(a[i+1]);
			}
			else {
				System.out.println(a[i]);
			}
		}
	}

}
