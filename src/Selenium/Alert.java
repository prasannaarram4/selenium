package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Alert {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");
        
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links in eBay: " + links.size());
        for (WebElement link : links) {

            String url = link.getAttribute("href");

            if (url != null && !url.isEmpty()) {
         
                System.out.println("Link URL : " + url);
                System.out.println("---------------------------");
            
          
            }
        }
        


    }
}




