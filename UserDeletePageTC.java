package JavaByKiranPortal;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UserDeletePageTC {
		
	WebDriver driver;
	String website;
	
	@BeforeClass      // static block
	public void beforeAllMethodOnce() {
		website = "file:///D:/web/Offline%20Website/index.html";
		// driver = new ChromeDriver();  // class level
		System.out.println("Start of all test cases*******");
	}
	
	@AfterClass
	public void afterAllMethodsOnce() {
		driver.quit();
		System.out.println("End of all test cases-----thanks*****");
	}
	
	@BeforeMethod // constructor
	public void beforeMethodCode() {
		driver = new ChromeDriver();  // class level
		driver.get(website);  // load web page
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		System.out.println("Page is ready");
	}
	
	@AfterMethod
	public void afterMethodCode() {
		driver.close();
	}
	
  
  @Test
  public void tc01CheckUserDelete() {
	  driver.findElement(By.id("email")) .sendKeys("kiran@gmail.com");
	  driver.findElement(By.id("password")).sendKeys("123456");
	  driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();
	  driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[3]/a")).click();
	  driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div/div[2]/table/tbody/tr[2]/td[8]/a/span")).click();
	  Alert al = driver.switchTo().alert();
	  al.accept();
	   
	  
  }
}
