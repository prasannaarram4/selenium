package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class EbayActall {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("//span[text()='My eBay']"));
		 //MOUSE OVER
		 act.moveToElement(ele).build().perform();
		 Thread.sleep(3000);
//		WebElement ele1 = driver.findElement(By.xpath(""));
//		ele1.click();
//		//RIGHT CLICK
//		 WebElement search = driver.findElement(By.className("gh-search-button__label"));
//		 act.contextClick(search).perform();
//		 Thread.sleep(3000);
//		
		
		
	
		
	}

}
