package GUILoginElements;

import java.io.IOException;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import BaseTest.BaseTest;
import GUIElements.TestAutomation;
import Screenshot.Screenshot;


public class GUILogin extends Screenshot
{

	Screenshot sc = new Screenshot();
	@Test
	public void enterName() throws IOException 
	{
		TestAutomation testAutomation = new TestAutomation(driver);
		testAutomation.enterName();
		sc.captureScreenshot("username");
	}
	
	@Test
	public void enterEmail() throws IOException
	{
		TestAutomation testAutomation = new TestAutomation(driver);
		
		testAutomation.enterEmail();
		sc.captureScreenshot("email");
	}
	
	
	@Test
	public void enterPhone() throws IOException
	{
		TestAutomation testAutomation = new TestAutomation(driver);
		
		testAutomation.enterPhone();
		
		sc.captureScreenshot("Phone");
	}
	
	@Test
	public void enterAddress() throws IOException
	{
		TestAutomation testAutomation = new TestAutomation(driver);
		
		testAutomation.enterAddress();
		
		sc.captureScreenshot("Address");
	}
}
