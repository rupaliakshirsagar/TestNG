package SeleniumAssignment;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazoneToySerch {

	public static void main(String[] args) {
	
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
		
		//also can work with scanner class
		/*Scanner sc= new Scanner(System.in);
		e1.sendKeys(sc.next());*/
		
		
		
		e1.sendKeys("Toys");
		e1.sendKeys(Keys.ENTER);
		
		//driver.findElement(By.id("nav-search-submit-button")).click();
		

	}

}
