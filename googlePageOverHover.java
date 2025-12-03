package multiBrowserCrossB;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class googlePageOverHover extends baseClassforLaunchingBrowser {
	@Test
	public void overHover() throws InterruptedException
	{
		WebElement element=driver.findElement(By.linkText("Gmail"));
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
		Thread.sleep(2000);
		
	}

}
