package Apmosys;

import java.util.HashMap;
import java.util.Map;

public class Mahape {

	public static void main(String[] args) 
	{
		String s = "Apmosys technologies";
		
		HashMap<Character, Integer> data = new HashMap<>();

		
		for(int i=0; i<s.length(); i++) 
		{
			char ch = s.charAt(i);
			
			if(!data.containsKey(ch)) 
			{
				data.put(ch, 1);
			}
			else {
				data.put(ch, data.get(ch) + 1);
			}
		}
		System.out.println(data + " ");
	}

}
