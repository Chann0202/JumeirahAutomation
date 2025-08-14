package com.jumeirah.automatiom.bookingflow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.jumeirah.jcom.automation.constants.CommonConstants;

public class ContactUs {
	  @Test
		public void main() throws InterruptedException {
		  WebDriver driver=new ChromeDriver();
			driver.get(CommonConstants.PROD_URL);
			driver.manage().window().maximize();
			Thread.sleep(10000);
			JavascriptExecutor js = (JavascriptExecutor)driver;
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("a[href='/en/jumeirah-group/contact-us']")).click();
	        Thread.sleep(5000);
	        js.executeScript("window.scrollBy(0,600)");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//span[@class='imgSection']")).click();
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,200)");
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,-200)");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//div[text()='Jumeirah One']")).click();
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,300)");
	        Thread.sleep(1000);
	        driver.findElement(By.name("firstName")).sendKeys("Pritam");
	        Thread.sleep(1000);
	        driver.findElement(By.name("lastName")).sendKeys("Kundu");
	        Thread.sleep(1000);
	        driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//span[@class='imgSection']")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//div[text()='JUMEIRAH ONE ACCOUNT']")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.name("sub-topic")).click();
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,300)");
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,-300)");
	        Thread.sleep(1000);
	        driver.findElement(By.name("sub-topic")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.name("characters")).sendKeys("I am not able to create account,getting member exists error.");
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,300)");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//div[text()='SUBMIT']")).click();
	        Thread.sleep(5000);
	        js.executeScript("window.scrollBy(0,350)");
}
}