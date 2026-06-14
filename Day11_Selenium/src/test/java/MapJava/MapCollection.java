package MapJava;

import java.util.HashMap;

import org.apache.commons.collections4.map.HashedMap;

public class MapCollection {

	public static void main(String[] args) 
	{
		String name = "automation";
		
		HashMap<Character, Integer> data = new HashMap<>();
		
		for(int i=0; i<name.length(); i++) 
		{
			char ch = name.charAt(i);
			if(!data.containsKey(ch))
			{
				data.put(ch, 1);
			}
			else 
			{
				data.put(ch, data.get(ch) + 1);
			}
		}
		
		System.out.print(data + " ");

	}

}
