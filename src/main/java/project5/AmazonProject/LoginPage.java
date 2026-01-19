package project5.AmazonProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
	
	
	//@FindBy(xpath="//*[@id=\"app\"]/div/div/div[1]/header/div[2]/div[2]/div/div/div/div/div/div[2]/button")
	//private WebElement Locationbutton; 
	
	@FindBy(name="select-locality")
	WebElement locationselect;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div/div/div[1]/header/div[2]/div[2]/div/div/div[2]/div/div/div[1]/div[2]/div[1]")
	WebElement BangaloreLocation;
	
	@FindBy(xpath="//div[text()='Login']")
	private WebElement LoginButton; 
	//d.get("https://blinkit.com/?srsltid=AfmBOorrV_p2YHl-7lTJHoFqlWn4do5JiKNH9Q0v6W1-H9OtB2WJxg_C");
	
	@FindBy(xpath="//input[@placeholder='Enter mobile number']")
	private WebElement mobileNoButton; 
	
	@FindBy(xpath="//button[text()='Continue']")
	private WebElement continuebutton;
	
	public void Location()
	{
		locationselect.sendKeys("Whitefeild");
		
	}
	
	public void bangluru()
	{
		BangaloreLocation.click();
	}
	
	/*public void detectLocation()
	{
		Locationbutton.click();
	}*/
	
	public void Loginmethod()
	{
		LoginButton.click();
	}
	public void MobileNo()
	{
		mobileNoButton.sendKeys("8095378203");
	}
	public void Cnt()
	{
		continuebutton.click();
	}
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	

	 

	
}
