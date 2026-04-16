package JavaByKiranPortal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTC {
	@Test
	public void tc01CheckingTitle() {
		String mywebsite = "file:///D:/web/Offline%20Website/index.html";
		WebDriver driver = new ChromeDriver();
		driver.get(mywebsite);

		String expTitle = "JavaByKiran | Log in"; // Excel BRD
		String actTitle = driver.getTitle();
		driver.close();
		Assert.assertEquals(actTitle, expTitle);
	}
	
   @Test
	public void tc02CheckingCaptionLabel() {
		String mywebsite = "file:///D:/web/Offline%20Website/index.html";
		WebDriver driver = new ChromeDriver();
		driver.get(mywebsite);
		
		driver.findElement(By.id("email")).sendKeys("kiran@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();
		System.out.println(driver.getTitle());
		String expTitle = "JavaByKiran | Dashboard"; // Excel BRD
		String actTitle = driver.getTitle();
		driver.close();
		Assert.assertEquals(actTitle, expTitle);
	}
   @Test
  
	public void tc03IsLogoutVisible() {
		String mywebsite = "file:///D:/web/Offline%20Website/index.html";
		WebDriver driver = new ChromeDriver();
		driver.get(mywebsite);

		driver.findElement(By.id("email")).sendKeys("kiran@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();
		System.out.println(driver.getTitle());		
		
		WebElement logut=driver.findElement(By.xpath("/html/body/div/header/nav/div/ul/li/a"));
		System.out.println(driver.getTitle());
		Assert.assertTrue(logut.isDisplayed(),"visible");
		driver.close();
		
	}
	
    @Test
	public void tc04IsLogoutClicked() {
		String mywebsite = "file:///D:/web/Offline%20Website/index.html";
		WebDriver driver = new ChromeDriver();
		driver.get(mywebsite);
		driver.findElement(By.id("email")).sendKeys("kiran@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();
		System.out.println(driver.getTitle());		
		
		WebElement logut=driver.findElement(By.xpath("/html/body/div/header/nav/div/ul/li/a"));
		logut.click();
		driver.close();

	}
    @Test
      
	
	public void tc05CheckSubjectSeleniumIsAddedOrNot() {
		String mywebsite = "file:///D:/web/Offline%20Website/index.html";
		WebDriver driver = new ChromeDriver();
		driver.get(mywebsite);
		driver.findElement(By.id("email")).sendKeys("kiran@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();
		

		String expSub = "Selenium"; // Excel BRD
		String actSub = driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div[1]/div/div[1]/h3 "))
				.getText();
		System.out.println("actCaption live > " + actSub);
		Assert.assertEquals(expSub, actSub);
	}
}
