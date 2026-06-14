package HashSet;

import java.util.HashMap;
import java.util.HashSet;

public class Set {

	public static void main(String[] args) 
	{
		int a[] = { 8,1,7,2,6,3,5,2 };
		
		for(int i=0; i<a.length; i++) 
		{
			for(int j=i+1; j<a.length; j++) 
			{
				if(a[i] > a[j]) 
				{
					int t = a[i];
					a[i] = a[j];
					a[j] = t;
				}
			}
		}
		
		for(int arr: a) 
		{
			System.out.print(arr + " ");
		}

	}

}
