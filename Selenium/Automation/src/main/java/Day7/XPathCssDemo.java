
package Day7;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathCssDemo {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/login");

        // CSS selector
        WebElement usernameCSS = driver.findElement(
                By.cssSelector("input[id='username']")
        );

        System.out.println("CSS Selector: " + usernameCSS.isDisplayed());

        // XPath using attribute
        WebElement usernameXPath = driver.findElement(
                By.xpath("//input[@id='username']")
        );

        System.out.println("XPath Attribute: " + usernameXPath.isDisplayed());

        // XPath using an actual link
        WebElement link = driver.findElement(
                By.xpath("//a[contains(.,'Elemental Selenium')]")
        );

        System.out.println("Link text: " + link.getText());

        // XPath with index
        WebElement firstLink = driver.findElement(
                By.xpath("(//a)[1]")
        );

        System.out.println("First link: " + firstLink.getText());

        driver.quit();
    }
}
