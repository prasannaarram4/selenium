package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://letcode.in/test");
		WebElement ele = driver.findElement(By.xpath("//p[text()=' Shadow ']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()",ele);
		WebElement ele1 = driver.findElement(By.xpath("//a[text()=' DOM ']"));
		ele1.click();
		
	}
	

}
