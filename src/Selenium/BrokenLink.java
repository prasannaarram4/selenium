package Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class BrokenLink{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		 WebElement ele = driver.findElement(By.xpath("//span[starts-with(text(),'Account & Lists')]"));
		 act.moveToElement(ele).build().perform();
//		 driver.close();
		 WebElement ele1 = driver.findElement(By.xpath("//span[starts-with(text(),'Explore Showroom')]"));
		 ele1.click();	
	}
	}

