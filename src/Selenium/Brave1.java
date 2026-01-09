package Selenium;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brave1 {
 
	public static void main(String[] args) throws IOException {

		WebDriver driver=new ChromeDriver();

		driver.get("https://www.snapdeal.com/");

		driver.manage().window().maximize();

		WebElement ele = driver.findElement(By.xpath("//span[@class ='sc-49edc83e-5 kYyUoL']"));

				JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].style.color='green'", ele);


	}
 
}
 