package multiBrowserCrossB;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class baseClassforLaunchingBrowser {//Working
	WebDriver driver;
	@Parameters("ChooseBrowser")
	@BeforeMethod
	public void launchBrowser(String browsername)
	{
		if(browsername.equals("Chrome"))
		{
			driver=new ChromeDriver();
		}
		if(browsername.equals("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		if(browsername.equals("Edge"))
		{
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.navigate().refresh();
		driver.get("https://www.google.com/");
	}
	@AfterMethod
	public void closeWindow()
	{
		driver.quit();
	}

}
