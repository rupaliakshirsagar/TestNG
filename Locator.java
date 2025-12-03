package SeleniumAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator{
    public static void main(String[] args) {
        // Set path for ChromeDriver if not in system PATH
        //System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

        // Launch browser
        ChromeDriver driver = new ChromeDriver();

        // Open a sample website
        driver.get("https://www.example.com");  // Replace with your test site

        // 1. Locate by ID
        WebElement elementById = driver.findElement(By.id("username"));
        elementById.sendKeys("Atul123");

        // 2. Locate by Name
        WebElement elementByName = driver.findElement(By.name("password"));
        elementByName.sendKeys("mypassword");

        // 3. Locate by TagName
        WebElement elementByTag = driver.findElement(By.tagName("button"));
        elementByTag.click();

        // 4. Locate by ClassName
        WebElement elementByClass = driver.findElement(By.className("login-btn"));
        elementByClass.click();

        // 5. Locate by LinkText
        WebElement elementByLinkText = driver.findElement(By.linkText("Forgot Password"));
        elementByLinkText.click();

        // 6. Locate by PartialLinkText
        WebElement elementByPartialLink = driver.findElement(By.partialLinkText("Forgot"));
        elementByPartialLink.click();

        // Close browser adsad
        driver.quit();
    }
}
