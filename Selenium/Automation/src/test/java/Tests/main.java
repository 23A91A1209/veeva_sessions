package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class main {
     public static void main(String[] args) throws InterruptedException  {
         WebDriver driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://maya.adityauniversity.in/sign-in");

         LoginTest  lp = new LoginTest(driver);
         lp.TestLogin();
         lp.Testyes();



         NavigationsTest navigation = new NavigationsTest(driver);
         navigation.testmymaya();

         navigation.testowlcode();
     }


}
