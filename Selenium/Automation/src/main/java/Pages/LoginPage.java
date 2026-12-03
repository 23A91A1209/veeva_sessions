package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    By username= By.name("roll_no");
    By password= By.name("password");
    By LoginButton = By.xpath("//button[@type='submit']");
    By yes_ele = By.xpath("//*[@id='react-confirm-alert']//button[normalize-space()='Yes']");
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void Username(String user){

        driver.findElement(username).sendKeys(user);
    }

    public void password(String pass) {

        driver.findElement(password).sendKeys(pass);
    }

    public void clickable() throws InterruptedException{
        // Wait until Sign In button is present
        WebElement button = wait.until(
                ExpectedConditions.presenceOfElementLocated(LoginButton)
        );

        // Scroll down to make Sign In visible
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "window.scrollBy(0, 500);"
        );

        // Wait until Sign In button is clickable
        wait.until(
                ExpectedConditions.elementToBeClickable(LoginButton)
        ).click();
        Thread.sleep(2000);



//        WebElement button = wait.until(
//                ExpectedConditions.presenceOfElementLocated(LoginButton)
//        );
//
//        // Scroll until the button is visible
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].scrollIntoView({block:'center'});",
//                button
//        );
//
//        // Wait until the button is clickable and click
//        wait.until(
//                ExpectedConditions.elementToBeClickable(LoginButton)
//        ).click();
    }
    public void clickyes() throws InterruptedException{
        WebElement yesButton = wait.until(
                ExpectedConditions.elementToBeClickable(yes_ele)
        );

        yesButton.click();
        Thread.sleep(2000);

    }


}
