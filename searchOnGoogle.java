package multiBrowserCrossB;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class searchOnGoogle extends baseClassforLaunchingBrowser{

	@Test
	public void searchMethod() throws InterruptedException
	{
		WebElement e1=driver.findElement(By.id("APjFqb"));
		e1.sendKeys("Flowers",Keys.ENTER);//we can write 2 methods using comma also and + also
		Thread.sleep(2000);
	}
	
}
