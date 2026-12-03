package Bascis;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class BrowserCommands {
     public static void main(String[] args) {
         WebDriver driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://www.google.com");
         driver.navigate().to("https://www.wikipedia.org");
         driver.navigate().back();
         driver.navigate().forward();
         driver.navigate().refresh();
         String title=driver.getTitle();
         String url=driver.getCurrentUrl();
         String pageSource=driver.getPageSource();
         String windowId=driver.getWindowHandle();
         driver.quit();

     }


}
