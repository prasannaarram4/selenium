//package Selenium;
//
//
//import org.bouncycastle.util.Exceptions;
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//
//public class Ajio {
//	public static void main(String[] args) throws Exception  {
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.ajio.com/");
//		WebElement ele = driver.findElement(By.name("searchVal"));
//		ele.sendKeys("Frocks");
//		Thread.sleep(3000);
//		for(int i=0;i<5;i++) {
//			ele.sendKeys(Keys.ARROW_DOWN);
//			Thread.sleep(3000);
//		}
//		ele.sendKeys(Keys.ENTER);
//	}
//	}



package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ajio {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.ajio.com/");

        WebElement searchBox = driver.findElement(By.name("searchVal"));
        searchBox.sendKeys("Frocks");

        Thread.sleep(2000);   // temporary wait

        searchBox.sendKeys(Keys.ENTER);
    }
}
