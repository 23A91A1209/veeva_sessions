package Tests;

import Pages.Navgigations;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NavigationsTest {
  WebDriver driver;

    public NavigationsTest(WebDriver driver) {
        this.driver = driver;
    }
    public void testmymaya() throws InterruptedException{
        Navgigations np= new Navgigations(driver);
        np.clickmymaya();
    }

    public void testowlcode() throws InterruptedException{
        Navgigations p = new Navgigations(driver);
        p.clickowlcode();
    }


}
