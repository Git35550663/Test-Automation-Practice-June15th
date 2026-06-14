package DataDrivenTest;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDriven {

	static TakesScreenshot ts;
	
	static JavascriptExecutor js;
	
	WebDriver driver;
	@BeforeClass
	public void openStadSolution() 
	{
		 driver = new EdgeDriver();
		
		driver.get("https://lms.stadsolution.com/login");
		
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
	}
	
	
	
	@Test
	public void enterUsernameAndPassword() 
	{	
		HashMap<String,String> mapData = new HashMap<String, String>();
		mapData.put("email", "kishan19k");
		mapData.put("password" , "1956sad");
		
		mapData.put("email", "kishan19k@gmail.com");
		mapData.put("password", "1956stad");
		
		mapData.put("email", "kishan19k@gmail.com");
		mapData.put("password", "1956stad");
		
		WebElement emailId = driver.findElement(By.id("email"));
		emailId.sendKeys(mapData.get("email"));
		emailId.sendKeys(mapData.get("password"));
		
		
		js = (JavascriptExecutor)driver;
	
		js.executeScript("arguments[0].value=arguments[1];", emailId);
		
		
		WebElement passwordField = driver.findElement(By.name("password"));
	
		js.executeScript("arguments[0].value=arguments[1];", passwordField);
	
	//	System.out.println("enailid:" + email);
		//System.out.println("password:" + password);
	}
	
	
		@Test(dependsOnMethods = "enterUsernameAndPassword")
		public  void stadLogin() 
		{
			
		}
	
	
//	@DataProvider(name = "enterUsernameAndPassword")
//	public Object[][] getData()
//	{
//		return new Object[][] 
//			{
//				{"kishan19k", "1956sad"},
//				{"admin@stad.com", "admin@123"},
//				{"kishan19k@gmail.com", "1956stad"}
//			};


		
	



}
