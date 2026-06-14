package FileReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReading {

	public static void main(String[] args) throws IOException
	{
		FileReader file = new FileReader("");
		
		BufferedReader buffer = new BufferedReader(file);

		String str;
		while( (str = buffer.readLine()) != null) 
		{
		
			
			
		}
	}

}
