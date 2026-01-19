package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass_Amazon extends listenersLogic
{

	@Parameters("browser")
	@BeforeMethod
	public void lauchBrowser(String NameOfTheBrowser)
	{
		if(NameOfTheBrowser.equals("Chrome"))
		{
			driver = new ChromeDriver();
		}
		if(NameOfTheBrowser.equals("Firefox"))
		{
			driver = new FirefoxDriver();
		}
		if(NameOfTheBrowser.equals("Edge"))
		{
			driver = new EdgeDriver();
		}
	
		driver.get("https://blinkit.com/?srsltid=AfmBOorrV_p2YHl-7lTJHoFqlWn4do5JiKNH9Q0v6W1-H9OtB2WJxg_C");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	
	}
	
	@AfterMethod
	public void QuitBrowser()
	{
		//driver.quit();
	}
}
