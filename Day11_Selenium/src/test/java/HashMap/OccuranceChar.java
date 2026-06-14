package HashMap;

import java.util.HashMap;

public class OccuranceChar {

	public static void main(String[] args) 
	{
		String a = "India is my country";
		
		HashMap<Character, Integer> map = new HashMap<>();
		
		for(int i=0; i<a.length(); i++) 
		{
			char ch = a.charAt(i);
			if(!map.containsKey(ch)) 
			{
				map.put(ch, 1);
			}
			else {
				map.put(ch, map.get(ch) + 1);
			}
		}
		
		System.out.println(map);
	}

}
