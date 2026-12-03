
package Day8;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/login");

        // CSS selector - using id
        WebElement idElement = driver.findElement(
                By.cssSelector("input#username")
        );
        System.out.println("CSS ID: " + idElement.isDisplayed());

        // CSS selector - using class
        WebElement classElement = driver.findElement(
                By.cssSelector("input.radius")
        );
        System.out.println("CSS Class: " + classElement.isDisplayed());

        // CSS selector - attribute and value
        WebElement attributeElement = driver.findElement(
                By.cssSelector("input[name='username']")
        );
        System.out.println("CSS Attribute: " + attributeElement.isDisplayed());

        // CSS selector - starts with
        WebElement startsWithElement = driver.findElement(
                By.cssSelector("input[id^='user']")
        );
        System.out.println("Starts with: " + startsWithElement.isDisplayed());

        // CSS selector - ends with
        WebElement endsWithElement = driver.findElement(
                By.cssSelector("input[id$='name']")
        );
        System.out.println("Ends with: " + endsWithElement.isDisplayed());

        // Relative XPath
        WebElement relativeXPath = driver.findElement(
                By.xpath("//input[@id='username']")
        );
        System.out.println("Relative XPath: " + relativeXPath.isDisplayed());

        // XPath using name attribute
        WebElement nameXPath = driver.findElement(
                By.xpath("//input[@name='username']")
        );
        System.out.println("Name XPath: " + nameXPath.isDisplayed());

        driver.quit();
    }
}
