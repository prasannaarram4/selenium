package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class EbayTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com/");
//        Thread.sleep(5000);

        WebElement dropdown = driver.findElement(By.className("gh-search-categories"));
        Select select = new Select(dropdown);
        
        List<WebElement> options = select.getOptions();
        System.out.println("Dropdown options:");
        for (WebElement opt : options) {
        	String click1=opt.getText();
            System.out.println(opt.getText());
            Thread.sleep(1000);
            if(click1.equals("Books")) {
//         	select.selectByVisibleText("Books");
         	select.selectByValue("2984");
//            	select.selectByIndex(4);
            	break;
            }
        }
        
        Thread.sleep(3000);
        //select.selectByIndex(3);

        
//       if()
        // Select one option
//        select.selectByVisibleText("Amazon Fresh");
//        System.out.println("Selected option: " + select.getAllSelectedOptions().getFirst());

        Thread.sleep(5000);
        driver.quit();
    }
}

