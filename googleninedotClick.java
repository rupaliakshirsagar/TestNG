package SeleniumAssignment;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class googleninedotClick {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();

        // Locate the 9-dot apps icon
        WebElement ninedot = driver.findElement(By.xpath("//a[@aria-label='Google apps']"));
        ninedot.click();
        Thread.sleep(2000);
        //WebElement youtubeIcon = driver.findElement(By.xpath("//a[@aria-label='YouTube']"));
        //youtubeIcon.click();
       WebElement frameLocatedat= driver.findElement(By.name("app"));
        driver.switchTo().frame(frameLocatedat);//use element not string
       // WebElement youtube = driver.findElement(By.xpath("//a[@aria-label='YouTube']"));
       // youtube.click();
        WebElement youtube = driver.findElement(By.linkText("YouTube"));
        youtube.click();
     // Switch back to main page context
        driver.switchTo().defaultContent();//again need to switch back on main window

        // Wait for YouTube to load
        Thread.sleep(5000);

        // Locate YouTube search bar and type query
        WebElement searchYoutubeBar = driver.findElement(By.name("search_query"));
        searchYoutubeBar.sendKeys("India history");
        searchYoutubeBar.sendKeys(Keys.ENTER);

        Thread.sleep(5000);
driver.quit();
        
        
        
    }}


