package JavaByKiranPortal;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NewRegisterAddPageTC {
  @Test
  public void CheckNewRegisterAddOrNot() {
	  String mywebsite = "file:///D:/web/Offline%20Website/index.html";
		WebDriver driver = new ChromeDriver();
		driver.get(mywebsite);

		driver.findElement(By.xpath("/html/body/div/div[2]/a")).click();
		driver.findElement(By.id("name")).sendKeys("name");
		driver.findElement(By.id("mobile")).sendKeys("mobile");
		driver.findElement(By.id("email")).sendKeys("email");
		driver.findElement(By.id("password")).sendKeys("password");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[5]/div/button")).click();
		Alert al = driver.switchTo().alert();
		al.accept();
  }
}
