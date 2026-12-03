package Tests;
import Pages.LoginPage;
import org.apache.commons.logging.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class LoginTest {
    public static void main(String[] args) throws InterruptedException{
//        LoginPage lp = new LoginPage();
//        lp.login();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://maya.adityauniversity.in/sign-in");
        Thread.sleep(3000);
        LoginPage lp = new LoginPage(driver);
        lp.Username("23A91A1209");
        lp.password("Mounika@123");
        lp.clickable();
    }

}
