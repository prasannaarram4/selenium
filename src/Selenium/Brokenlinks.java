package Selenium;

import java.net.URL;
import java.rmi.AccessException;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks {

	public static void main(String[] args) throws InterruptedException, Exception, AccessException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		int count = 0;
		Thread.sleep(3000);
		List<WebElement> eleList = driver.findElements(By.tagName("a"));
		for (WebElement ele : eleList) {
			
			String url = ele.getAttribute("href");
			System.out.println(url);
			if(url==null || url.isBlank() || url.isEmpty()) {
				count++;
				System.err.println("Display the empty url : "+ url+" "+count);
				continue;
			}
			if(!url.contains("https://www.amazon.in/")) {
				count++;
				System.out.println("Broken url : "+url+" "+count);
				continue;
			}
			HttpsURLConnection connections = (HttpsURLConnection) (new URL(url).openConnection());
			connections.setRequestMethod("HEAD");
			connections.connect();
			int code = connections.getResponseCode();
			if(code>=500) {
				count++;
			System.out.println("Responce Code "+code+"App is doen because of server down : " + url+ count);
			}
			if(code>=400 && code < 500 ) {
				count++;
				System.out.println("Responce Code "+code+"App is doen because of client issue : " + url+ count);
			}
			if(code>=300 && code < 400) {
				count++;
			System.out.println("Responce Code "+code+"Redirect to the page : " + url+ count);
			}
			if(code>=200 && code < 300) {
				count++;
			System.err.println("Responce Code "+code+"success message : " + url+ count);
			}
			if(code>=100 && code < 200) {
				count++;
				System.out.println("Responce Code "+code+"information page : " + url+ count);
			}

		}
	}
}
