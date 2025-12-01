package testNgPkg1;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class addToWhishList {
	
	@Test
	public void whishListAdd() throws InterruptedException {
	ChromeDriver driver= new ChromeDriver();
	
    driver.manage().window().maximize();
		driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F%26tag%3Dgooghydrabk1-21%26ref%3Dnav_signin%26adgrpid%3D155259814033%26hvpone%3D%26hvptwo%3D%26hvadid%3D674842289458%26hvpos%3D%26hvnetw%3Dg%26hvrand%3D714563109005403493%26hvqmt%3De%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9062111%26hvtargid%3Dkwd-316976913760%26hydadcr%3D5626_2359481%26gad_source%3D1&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
		Thread.sleep(3000);
		WebElement e1= driver.findElement(By.name("email"));
		e1.click();
		e1.sendKeys("automationbytanay@gmail.com");	
		WebElement e2= driver.findElement(By.className("a-button-input"));
		e2.click();
		WebElement e3= driver.findElement(By.name("password"));
		e3.sendKeys("Test@001122");
		WebElement e4= driver.findElement(By.id("signInSubmit"));
		e4.click();
		
		WebElement itemSearch=driver.findElement(By.id("twotabsearchtextbox"));
		itemSearch.sendKeys("shoes"+Keys.ENTER);//we can write combile also in one sendkeys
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
		WebElement whishlistButton=driver.findElement(By.id("add-to-wishlist-button-submit"));
		whishlistButton.click();

}
}
