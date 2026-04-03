package org.test;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
	WebDriver driver ;
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test
	public void verifyLoginWithInvalidCredentials() {
		driver.findElement(By.name("username")).sendKeys("oranium");
		driver.findElement(By.name("password")).sendKeys("oranium123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		Assert.assertTrue(driver.getCurrentUrl().contains("login"));
	}
	
	@Test
	public void verifyLoginWithValidCredentials() throws InterruptedException {
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Thread.sleep(3000);
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
	}
	
	@AfterMethod
	public void tear() {
		driver.quit();
	}
}
