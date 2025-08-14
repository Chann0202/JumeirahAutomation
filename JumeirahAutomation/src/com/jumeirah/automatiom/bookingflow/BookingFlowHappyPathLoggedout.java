package com.jumeirah.automatiom.bookingflow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.jumeirah.jcom.automation.constants.CommonConstants;


public class BookingFlowHappyPathLoggedout {
    @Test
	public void main() throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get(CommonConstants.PROD_URL);
		driver.manage().window().maximize();
		Thread.sleep(10000);
		driver.findElement(By.className("book-now")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"tabs--1--panel--0\"]/div[1]/div/div[1]/div[3]")).click();
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,100)");
	     Thread.sleep(1000);
		driver.findElement(By.className("book-now")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"filterHeader\"]/div[2]/div[2]/div/div[2]/div[2]/div/div/div[2]/div[2]/div[3]/div[1]/div[7]/div/span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"filterHeader\"]/div[2]/div[2]/div/div[2]/div[2]/div/div/div[2]/div[2]/div[3]/div[2]/div[1]/div/span[1]")).click();
		Thread.sleep(2000);
		//JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(1000);
        driver.findElement(By.className("btn-discover-stay")).click();
        Thread.sleep(10000);
        driver.findElement(By.xpath("//*[@id=\"boooking-header\"]/div[3]/div[1]/div/span/div/div/button/span[2]/img")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[5]/div/div[1]/div/div/div/div[3]/div[2]/div[4]/div[1]")).click();
        Thread.sleep(1000);
       /* driver.findElement(By.className("icon")).click();
        Thread.sleep(1000);*/
         js.executeScript("window.scrollBy(40,1080)");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"3\"]/div[2]/div/div[3]/button/span[2]/span[1]")).click();
        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0,1350)");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"room\"]/div[6]/div/div/div/div[4]/div[3]/div[1]/div[2]/div[1]/div[2]/div[2]/button")).click();
        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0,600)");
        Thread.sleep(1000);
        driver.findElement(By.className("jumeirah-primary-btn")).click();
        Thread.sleep(1000);
        js.executeScript("window.scrollBy(0,130)");
        Thread.sleep(1000);
        driver.findElement(By.className("view-more-img")).click();
       Thread.sleep(1000);
       js.executeScript("window.scrollBy(0,400)");
       Thread.sleep(1000);
       driver.findElement(By.className("AdditionContineButton")).click();
       Thread.sleep(1000);
       driver.findElement(By.className("dot-button-wrapper")).click();
       Thread.sleep(1000);
       driver.findElement(By.name("firstName")).sendKeys("Pritam");
       Thread.sleep(1000);
       driver.findElement(By.name("lastName")).sendKeys("Kundu");
       Thread.sleep(1000);
       driver.findElement(By.name("phoneNumber")).sendKeys("8617281364");
       Thread.sleep(1000);
       driver.findElement(By.name("email")).sendKeys("mail2pritam.kundu@gmail.com");
       Thread.sleep(1000);
       js.executeScript("window.scrollBy(0,230)");
       Thread.sleep(1000);
       driver.findElement(By.name("addressGuest")).sendKeys("Sec5");
       Thread.sleep(1000);
       driver.findElement(By.name("cityGuest")).sendKeys("Kolkata");
       Thread.sleep(1000);
      Thread.sleep(1000);
      /* driver.findElement(By.className("arrow")).click();
       Thread.sleep(1000);
      driver.findElement(By.className("input-with-icon")).click();
      Thread.sleep(1000);*/
      driver.findElement(By.xpath("//*[@id=\"code-dropdown-with-search\"]/div")).click();
      Thread.sleep(1000);
      driver.findElement(By.id("code-search-input")).sendKeys("INDIA");
      Thread.sleep(1000);
      js.executeScript("window.scrollBy(0,100)");
      Thread.sleep(1000);
      driver.findElement(By.xpath("//*[@id=\"code-dropdown-with-search\"]/span[77]")).click();
      Thread.sleep(1000);
      js.executeScript("window.scrollBy(0,90)");
      Thread.sleep(1000);
      driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div[7]/div[2]/div[2]/div[3]/div[1]/div[1]/div/label")).click();
      Thread.sleep(1000);
      driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div[7]/div[2]/div[2]/div[3]/div[2]/div[1]/div/label")).click();
      Thread.sleep(1000);
      driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div[7]/div[2]/div[2]/div[3]/div[3]/div[1]/div/label")).click();
      Thread.sleep(1000);
      js.executeScript("window.scrollBy(0,500)");
      Thread.sleep(1000);
      driver.findElement(By.className("custom_button")).click();
      Thread.sleep(1000);
      js.executeScript("window.scrollBy(0,480)");
      Thread.sleep(1000);
      driver.findElement(By.name("cardNumber")).sendKeys("4111111111111111");
      Thread.sleep(1000);
      driver.findElement(By.name("MM")).sendKeys("12");
      driver.findElement(By.name("YY")).sendKeys("25");
      Thread.sleep(1000);
      driver.findElement(By.name("CVV")).sendKeys("123");
      Thread.sleep(1000);
      js.executeScript("window.scrollBy(0,170)");
      Thread.sleep(1000);
      js.executeScript("window.scrollBy(0,100)");
     System.out.println("Test Passed");
	}

}
