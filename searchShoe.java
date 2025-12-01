package testNgPkg1;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class searchShoe {
	@Test
	public void searchItem() throws InterruptedException
	{
		ChromeDriver driver= new ChromeDriver();
		//FirefoxDriver driver=new FirefoxDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(3000);	
		driver.navigate().refresh();
		WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("shoes"+Keys.ENTER);//we can write combile also in one sendkeys
		Thread.sleep(5000);
		//e1.sendKeys(Keys.ENTER);
		List<WebElement> allShoes=driver.findElements(By.xpath("//a[@class='a-link-normal s-no-outline']"));//sagale shoes ya list madhe store honar
		Thread.sleep(2000);
		allShoes.get(1).click();//list madhala pahila shoe la click kel 
		Set<String> parentChildWindowIDs=driver.getWindowHandles();
		Iterator<String> i=parentChildWindowIDs.iterator();
		String ParentWindowId=i.next();
		String childWindowId=i.next();
		driver.switchTo().window(childWindowId);
		Thread.sleep(3000);
		//driver.findElement(By.id("add-to-cart-button")).click();
	}

}
