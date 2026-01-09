package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class Myntrapage {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com");
		By by = By.className("desktop-searchBar");
		WebElement ele = driver.findElement(by);
		ele.sendKeys("nail");
		Thread.sleep(3000);
		String value = "nail polish";
		List<WebElement> listele = driver.findElements(By.xpath("//li[@class='desktop-suggestion null']"));
		System.out.println(listele.size());
		for(int i=0;i<listele.size();i++) {
			String data = listele.get(i).getText();
			Thread.sleep(3000);
			System.out.println(data);
			if(data.equals(value)) {
				listele.get(i).click();
				break;
			}
		}
	}
}
	