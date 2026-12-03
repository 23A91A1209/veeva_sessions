package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    By username= By.name("roll_no");
    By password= By.name("password");
    By LoginButton = By.xpath(
    "/html/body/div[1]/div/section/div/div/div/div/div/form/div[3]/button");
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

    public void clickable(){


        wait.until(ExpectedConditions.elementToBeClickable(LoginButton)).click();

    }


}
