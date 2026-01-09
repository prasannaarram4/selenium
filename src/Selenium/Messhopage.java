package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Messhopage {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in/");
	WebElement ele = driver.findElement(By.id("twotabsearchtextbox"));
	ele.sendKeys("mobile phone");
	Thread.sleep(4000);
	String value = "mobile phone under 15000";
	List<WebElement> listele = driver.findElements(By.xpath("//div[@class='s-suggestion s-suggestion-ellipsis-direction']"));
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