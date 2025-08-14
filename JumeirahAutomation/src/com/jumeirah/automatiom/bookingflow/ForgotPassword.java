package com.jumeirah.automatiom.bookingflow;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ForgotPassword {
	ChromeDriver driver;
	 
    @BeforeMethod
    public void startBrowser() throws InterruptedException {
          // Launching Chrome Browser
          ChromeOptions options = new ChromeOptions();
          options.addArguments("--guest");
          driver = new ChromeDriver(options);
          // Launching the Jumeirah Website
          driver.get("https://www.jumeirah.com/en/guest-user");
          // Maximize the Browser window
          driver.manage().window().maximize();
          Thread.sleep(2000);
    
}

@Test
public void TC_01() throws InterruptedException {
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,1000)");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[4]/div[2]/div[3]/a[2]")).click();
	Thread.sleep(2000);
	driver.findElement(By.name("userName")).sendKeys("2007434331");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[@class='forget-password-link' and @href='/en/forgot-password' and text()='Forgot Password']")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("member-number")).sendKeys("2007434331");
	Thread.sleep(2000);
	driver.findElement(By.id("lastName")).sendKeys("user");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[4]/section/div/div/div[2]/div[4]/button")).click();
	// User will receive an email notification to reset the password. 
	driver.close();
}
}
