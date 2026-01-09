package Selenium;
 
import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
 
public class OrangeHrm {
 
    public static void main(String[] args) throws Exception {
 
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
 
        Thread.sleep(4000);
 
        JavascriptExecutor je = (JavascriptExecutor) driver;
 
        WebElement login = driver.findElement(By.xpath("//h5[text()='Login']"));
        je.executeScript("arguments[0].style.background='orange'", login);
        je.executeScript("arguments[0].style.border='3px solid red'",login);
 
        
        WebElement Username = driver.findElement(By.xpath("//input[@name='username']"));
        je.executeScript("arguments[0].style.background='yellow'", Username);
        je.executeScript("arguments[0].style.border='3px solid orange'", Username);
        Username.sendKeys("Admin");
 
                WebElement Password = driver.findElement(By.xpath("//input[@name='password']"));
        je.executeScript("arguments[0].style.background='green'", Password);
        je.executeScript("arguments[0].style.border='3px solid orange'", Password);
        Password.sendKeys("admin123");
 
        
        WebElement Submit = driver.findElement(By.xpath("//button[@type='submit']"));
        je.executeScript("arguments[0].style.background='blue'", Submit);
        je.executeScript("arguments[0].style.border='3px solid orange'", Submit);
        Submit.click();
 
        Thread.sleep(3000);
 
     
        WebElement we6 = driver.findElement(By.xpath("//span[text()='Admin']/parent::a"));
        we6.click();
        Thread.sleep(2000);
 
    
        WebElement we7 = driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input"));
        we7.sendKeys("Prasanna");
        Thread.sleep(2000);
 
        
        WebElement we8 = driver.findElement(By.xpath("//button[normalize-space()='Reset']"));
        we8.click();
 
        Thread.sleep(3000);
 
        
        TakesScreenshot ts = (TakesScreenshot) driver;
        File f1 = ts.getScreenshotAs(OutputType.FILE);
 
        FileHandler.copy(f1, new File("orange5.png"));
        FileUtils.copyFile(f1, new File("./src/sc/orange.png"));
 
        driver.close();
    }
}
 
 


 