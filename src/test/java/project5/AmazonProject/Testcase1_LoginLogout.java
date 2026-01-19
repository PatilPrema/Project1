package project5.AmazonProject;

//Tc1:Navigate to login page, enter phone NO, OTP, verify homepage

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass_Amazon;
import utility.RetryLogic;
import utility.listenersLogic;

@Listeners(listenersLogic.class)
public class Testcase1_LoginLogout extends BaseClass_Amazon
{

	@Test(retryAnalyzer=RetryLogic.class)
	public void LoginTC()
	{

		LoginPage l1=new LoginPage(driver);
		l1.Location();
		l1.bangluru();
		l1.Loginmethod();
		l1.MobileNo();
		l1.Cnt();
	}
	
	
}
