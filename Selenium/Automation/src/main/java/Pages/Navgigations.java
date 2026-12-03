package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class Navgigations {
       WebDriver driver;
       WebDriverWait wait;

        By mymaya = By.xpath("//*[@id=\"main-wrapper\"]/header/div[2]/div/div/div[2]/nav/ul/li[1]/a");
        By owlcode = By.xpath("//*[@id=\"main-wrapper\"]/header/div[2]/div/div/div[2]/nav/ul/li[2]/a");
        public Navgigations(WebDriver driver) {
            this.driver = driver;
            wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        }
        public void clickmymaya() throws InterruptedException{
            wait.until(
                    ExpectedConditions.elementToBeClickable(mymaya)
            ).click();
            Thread.sleep(2000);
        }

        public void clickowlcode() throws InterruptedException{
            wait.until(
                    ExpectedConditions.elementToBeClickable(owlcode)
            ).click();
            Thread.sleep(2000);
        }


}
