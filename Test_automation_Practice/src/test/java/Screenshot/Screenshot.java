package Screenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import BaseTest.BaseTest;

public class Screenshot extends BaseTest {

	
	public void captureScreenshot(String fileName) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		String filePath = System.getProperty("user.dir") + fileName  + System.currentTimeMillis() + ".png";
		
		File target = new File(filePath);
		
		FileUtils.copyFile(src, target);
	}
}
