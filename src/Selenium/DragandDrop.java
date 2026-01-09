//package Selenium;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.Test;
//
//public class Testng {
//@Test
//	public void setUp() {
//	WebDriver driver = new ChromeDriver();
//driver.get("https://www.amazon.in/");
//driver.manage().window().maximize();
//}
//}




package Selenium;
 
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.Test;
 
public class DragandDrop {
	@Test
	public void setUp() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
 
		driver.get("https://jqueryui.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
		WebElement ele = driver.findElement(By.xpath("//a[text()='Draggable']"));
		ele.click();
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//a[text()='Droppable']"));
		ele1.click();
		Thread.sleep(2000);
		Actions action = new Actions(driver);
		Thread.sleep(2000);
 
		driver.switchTo().frame(0);
		WebElement draglocator = driver.findElement(By.xpath("//div[@id='draggable']"));
		Thread.sleep(2000);
		WebElement droplocator = driver.findElement(By.xpath("//div[@id='droppable']"));
		action.dragAndDrop(draglocator, droplocator).build().perform();
		Thread.sleep(5000);
		String bgcolor= droplocator.getCssValue("background-color");
	   String colorcode=Color.fromString(bgcolor).asRgb();
	   System.out.println(colorcode);
	   
//	   Assert.assertEquals(colorcode,"#fffa90");
	   Assert.assertEquals(colorcode, "rgb(255, 250, 144)");
//	   String bd = droplocator.getCssValue("border-color");
//	   String colorbd=Color.fromString(bd).asHex();
//	   System.out.println(colorbd);
//	   if(colorcode.equals("#fffa90")) {
//		   System.out.println("Script pass");
//	   }else {
		   System.out.println("Script failed");
	   }
//		driver.quit();
 
	}
