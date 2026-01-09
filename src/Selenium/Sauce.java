package Selenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Sauce {

    public static void main(String[] args) throws InterruptedException, IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://accounts.saucelabs.com/");

        JavascriptExecutor js = (JavascriptExecutor)driver;
        driver.manage().window().maximize();
        Thread.sleep(4000);

        WebElement User = driver.findElement(By.xpath("//input[@id='idToken1']"));
        js.executeScript("arguments[0].style.border='3px solid Red'", User);
        js.executeScript("arguments[0].style.background='yellow'", User);

        WebElement Password = driver.findElement(By.xpath("//input[@id='idToken2']"));
        js.executeScript("arguments[0].style.border='3px solid Red'", Password);
        js.executeScript("arguments[0].style.background='yellow'",Password);
        
        WebElement Login = driver.findElement(By.id("loginButton_0"));
        js.executeScript("arguments[0].style.border='3px solid Black'", Login);
        js.executeScript("arguments[0].style.background='pink'", Login);
        
        //Signin
        WebElement Signin = driver.findElement(By.xpath("//h3[@class='login__title']"));
        js.executeScript("arguments[0].style.color='green'", Signin);
        
//Username
        WebElement UserName = driver.findElement(By.xpath("//label[span='User Name']"));
        js.executeScript("arguments[0].style.color='green'", UserName);
        
       //Password
        WebElement Password1 = driver.findElement(By.xpath("//label[span='Password']"));
        js.executeScript("arguments[0].style.color='green'",Password1 );
        
        WebElement Remember = driver.findElement(By.xpath(" //span[@class='checkmark']"));
        js.executeScript("arguments[0].style.background='green'",Remember);
        
        TakesScreenshot ts = (TakesScreenshot) driver;
    	File f = ts.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(f,  new File("ele.png"));
        FileUtils.copyFile(f, new File(".//src//sc//ele.png1"));
    }
}
