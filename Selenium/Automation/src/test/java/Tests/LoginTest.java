package Tests;
import Pages.LoginPage;
import org.apache.commons.logging.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class LoginTest {
    WebDriver driver;
    public LoginTest(WebDriver driver) {
        this.driver = driver;
    }
    public void TestLogin() throws  InterruptedException{
        LoginPage lp = new LoginPage(driver);
        lp.Username("23A91A1209");
        lp.password("Mounika@123");
        lp.clickable();
    }
    public void Testyes() throws InterruptedException{
        LoginPage p = new LoginPage(driver);
        p.clickyes();
        Thread.sleep(2000);
    }


//    public static void main(String[] args) throws InterruptedException{
//        LoginPage lp = new LoginPage();
//        lp.login();
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://maya.adityauniversity.in/sign-in");

//        Thread.sleep(3000);


//    }

}
