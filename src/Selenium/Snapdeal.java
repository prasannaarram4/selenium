package Selenium;


import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Snapdeal {
public static void main(String[] args) throws InterruptedException, IOException {
	WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  
	driver.get("https://www.ecosia.org/");
	WebElement ele = driver.findElement(By.className("main-header__sign-up-button"));
	JavascriptExecutor js = (JavascriptExecutor)driver;
//	js.executeScript("arguments[0].style.border='3px solid pink'", ele);
	js.executeScript("arguments[0].style.background='green'", ele);
//	js.executeScript("arguments[0].style.color='yellow'", ele);
//	js.executeScript("arguments[0].style.fontSize='30px'", ele);
	TakesScreenshot ts = (TakesScreenshot) driver;  
	File f = ts.getScreenshotAs(OutputType.FILE);
    FileHandler.copy(f,  new File("ele.png"));
    FileUtils.copyFile(f, new File(".//src//sc//ele.png"));
//	ele.sendKeys("Selenium");
//	Thread.sleep(4000);
//	for(int i=0;i<=5;i++) {
//	ele.sendKeys(Keys.ARROW_DOWN);
//	Thread.sleep(4000);
//	
//	}
//	ele.sendKeys(Keys.ENTER);
			
	
}
}
