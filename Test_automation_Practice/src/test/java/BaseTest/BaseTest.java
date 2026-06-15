package BaseTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

	public static WebDriver driver;
	
	WebDriverWait wait;
	@BeforeClass
	public void openBrowser() 
	{
		driver = new EdgeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(8));
	}
	
	
	@AfterClass
	public void tearDown() 
	{
	
		if(driver!=null) 
		{
			driver.quit();
		}
		
	}
}
