package JavaByKiranPortal;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddUserPageTC {

	@Test
	public void tc01CheckAddUserPage() {
		String mywebsite = "file:///D:/web/Offline%20Website/index.html";
		WebDriver driver = new ChromeDriver();
		driver.get(mywebsite);

		driver.findElement(By.id("email")).sendKeys("kiran@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();
		driver.findElement(By.xpath("/html/body/div/aside/section/ul/li[3]/a")).click();
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/section[2]/div/div/div/div[1]/a/button")).click();
		driver.findElement(By.id("username")).sendKeys("Rutuja");
		driver.findElement(By.xpath("//*[@id=\"mobile\"]")).sendKeys("8056478392");
		driver.findElement(By.id("email")).sendKeys("rutu@gmail.com");
		driver.findElement(By.id("course")).sendKeys("MSc");
		driver.findElement(By.xpath("//*[@id=\"Female\"]")).click();
		driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[1]/div[6]/div/select/option[2]")).click();
		driver.findElement(By.id("password")).sendKeys("1234567");
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
       Alert al = driver.switchTo().alert();
       al.accept();
       
	}
}
