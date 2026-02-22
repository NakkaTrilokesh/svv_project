package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setup() throws InterruptedException {


        driver = new ChromeDriver();

        driver.manage().window().maximize();


        driver.get("file:///D:/Tracking-Test-Results/Tracking-Test-Results/dashboard/index.html");

        Thread.sleep(15000);
    }

    @After
    public void tearDown() throws InterruptedException {

        // Wait before closing (so result is visible)
        Thread.sleep(8000);

        driver.quit();
    }
}