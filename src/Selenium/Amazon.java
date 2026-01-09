
package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {


	public static void main(String[] args) throws Exception {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");
	Thread.sleep(3000);
	
	WebElement ele = driver.findElement(By.id("twotabsearchtextbox"));
	ele.sendKeys("Shampoo");
	Thread.sleep(3000);
	for(int i=0;i<5;i++) {
		ele.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
	}
	ele.sendKeys(Keys.ENTER);
}
}     
