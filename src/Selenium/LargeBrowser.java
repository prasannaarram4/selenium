package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LargeBrowser {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.google.com");

        WebElement ele = driver.findElement(By.id("APjFqb"));
        ele.sendKeys("Selenium");

        Thread.sleep(500);

        for(int i = 0; i <= 5; i++) {
            ele.sendKeys(Keys.ARROW_DOWN);
            Thread.sleep(300);
        }

        ele.sendKeys(Keys.ENTER);
    }
}

