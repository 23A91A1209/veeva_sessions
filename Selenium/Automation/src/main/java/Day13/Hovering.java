package Day13;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hovering {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open Website
        driver.get("https://the-internet.herokuapp.com/hovers");
        Actions actions = new Actions(driver);
//        WebElement image1 = driver.findElement(
//                By.xpath("//*[@id=\"content\"]/div/div[1]/img")
//        );
//        actions.moveToElement(iamge1).perform();
        actions.moveToElement(
                driver.findElement(By.xpath("(//div[@class='figure'])[1]"))
        ).perform();
        driver.findElement(
                By.xpath("(//div[@class='figcaption']//a)[1]")
        ).click();
//        driver.quit();
    }

}
