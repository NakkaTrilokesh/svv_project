package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ComparatorPage {

    WebDriver driver;

    public ComparatorPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterBuild1(String data) {
        driver.findElement(By.id("b1")).sendKeys(data);
    }

    public void enterBuild2(String data) {
        driver.findElement(By.id("b2")).sendKeys(data);
    }

    public void clickCompare() {
        driver.findElement(By.tagName("button")).click();
    }

    public String getResult() {
        return driver.findElement(By.id("result")).getText();
    }
}