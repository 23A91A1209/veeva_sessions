
package Day4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginTest {

    public static void main(String[] args) {

        // Set up ChromeDriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        try {
            // Maximize browser
            driver.manage().window().maximize();

            // Open login page
            driver.get("https://the-internet.herokuapp.com/login");

            // Wait until the username field is visible
            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(10)
            );

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("username")
            ));

            // Enter username
            driver.findElement(By.id("username"))
                    .sendKeys("tomsmith");

            // Enter password
            driver.findElement(By.id("password"))
                    .sendKeys("SuperSecretPassword!");

            // Click login button
            driver.findElement(By.cssSelector("button[type='submit']"))
                    .click();

            // Wait for successful login message
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("flash")
            ));

            // Print the result
            String message = driver.findElement(By.id("flash")).getText();

            System.out.println("Login Result: " + message);

        } finally {
            // Close browser
            driver.quit();
        }
    }
}
