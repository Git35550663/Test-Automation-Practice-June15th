package GUIElements;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestAutomation {

	WebDriver driver;
	
	static WebDriverWait wait;
	//constructor 
	public TestAutomation(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath = "//input[contains(@placeholder,'Enter Name')]")
	WebElement enterNameField;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Enter EMail')]")
	WebElement emailField;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Enter Phone')]")
	WebElement enterPhoneField;
	
	@FindBy(id = "textarea")
	WebElement AddressField;
	
	
	public void enterName() 
	{
		wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		wait.until(ExpectedConditions.elementToBeClickable(enterNameField)).sendKeys("Kishan Kumar");
	}
	
	
	public void enterEmail() 
	{
		wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		wait.until(ExpectedConditions.elementToBeClickable(emailField)).sendKeys("kishan19k@gmail.com");
		
		
	}
	
	public void enterPhone() 
	{
		wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		
		wait.until(ExpectedConditions.elementToBeClickable(enterPhoneField)).sendKeys("9136791956");
		
	}
	
	public void enterAddress() 
	{
		wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		
		wait.until(ExpectedConditions.elementToBeClickable(AddressField)).sendKeys("I 301, Marina Enclave, jankalyan nagar, Behind Billabong school, malad west, mumbai - 400095");
	}
	
}
