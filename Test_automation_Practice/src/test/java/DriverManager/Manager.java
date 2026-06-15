package DriverManager;

import org.openqa.selenium.WebDriver;

public class Manager {

	static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public void InitDriver(WebDriver driver1) 
	{
		driver.set(driver1);
	}

	
	public static WebDriver getDriver() 
	{
		return driver.get();
	}
	
	public void quitDriver() 
	{
		driver.remove();
	
		Manager.getDriver().quit();
	}
}
