package Draganddrop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.Test;

public class draganddrop {
	@Test
	public void setUP() throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		driver.switchTo().frame(0);
		Actions act = new Actions(driver);
		WebElement ele = driver.findElement(By.xpath("//img[@src='images/high_tatras2_min.jpg']"));
		WebElement ele1 = driver.findElement(By.xpath("//div[@id='trash']"));
		act.dragAndDrop(ele, ele1).build().perform();
		String bgcolor = ele1.getCssValue("background-color");
		String colorcode = Color.fromString(bgcolor).asHex();
		System.out.println(colorcode);
		Assert.assertEquals(colorcode, "#f6f6f6f");
	}

}