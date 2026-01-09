package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class AutoCompletedfeature {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		By by = By.name("q");
		WebElement ele = driver.findElement(by);
		ele.sendKeys("selenium");
		Thread.sleep(3000);
		String value = "selenium python";
		List<WebElement> listele = driver.findElements(By.xpath("//div[@class='lnnVSe']//div[contains(@class,'wM6W7d')]"));
		System.out.println(listele.size());
//		for(int i=0;i<listele.size();i++) {
//			String data = listele.get(i).getText();
//			Thread.sleep(3000);
//			System.out.println(data);
//			if(data.equals(value)) {
//				listele.get(i).click();
//				break;
//			}
//		}
		
		for (WebElement e : listele) {
			String data = e.getText();
			System.out.println(data);
			if(data.equals(value)) {
				e.click();
				break;
			}
			
		}
	}
 
}


