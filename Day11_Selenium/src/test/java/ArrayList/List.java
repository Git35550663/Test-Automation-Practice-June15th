package ArrayList;

import java.util.ArrayList;

public class List {

	public static void main(String[] args) 
	{
		ArrayList<Object> arr = new ArrayList<>();

		arr.add("5");
		arr.add(500);
		arr.add("Java");
		arr.add(151.5);
		
		for(Object a: arr) 
		{
			System.out.println(arr);
		}
	
		
	}

}
