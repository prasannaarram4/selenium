package Selenium;

import org.bouncycastle.util.Exceptions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Myntra {


	public static void main(String[] args) throws Exception {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.myntra.com/");
	WebElement ele = driver.findElement(By.className("desktop-searchBar"));
	ele.sendKeys("Frocks");
	Thread.sleep(3000);
	for(int i=0;i<5;i++) {
		ele.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
	}
	ele.sendKeys(Keys.ENTER);
}
}