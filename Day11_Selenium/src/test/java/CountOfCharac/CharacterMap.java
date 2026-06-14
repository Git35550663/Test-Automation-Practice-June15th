package CountOfCharac;

import java.util.HashMap;

public class CharacterMap {

	public static void main(String[] args) 
	{
		String s1 = "aaaaaaaabbbbbbbbbbccccccccccc";
		
		

		HashMap<Character, Integer> map = new HashMap<>();
		
		for(int i=0; i<s1.length(); i++) 
		{
			char ch = s1.charAt(i);
			
			if(!map.containsKey(ch)) 
			{
				map.put(ch, 1);
			}
			else {
				int count = map.get(ch);
				map.put(ch, count + 1);
			}
		}
		
		System.out.println(map);
	}

}
