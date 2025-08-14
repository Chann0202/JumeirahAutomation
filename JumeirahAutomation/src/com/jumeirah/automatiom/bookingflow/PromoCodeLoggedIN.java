package com.jumeirah.automatiom.bookingflow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.jumeirah.jcom.automation.constants.CommonConstants;

public class PromoCodeLoggedIN {
	@Test
	public void main() throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
			driver.get(CommonConstants.PROD_URL);
			driver.manage().window().maximize();
			Thread.sleep(10000);
			driver.findElement(By.className("login-link")).click();
			Thread.sleep(5000);
			driver.findElement(By.name("userName")).sendKeys(CommonConstants.userName);
			Thread.sleep(5000);
			driver.findElement(By.name("password")).sendKeys(CommonConstants.password);
			Thread.sleep(5000);
			driver.findElement(By.className("sirius-login-btn")).click();
			Thread.sleep(7000);
			 driver.findElement(By.className("close_button_container")).click();
			Thread.sleep(5000);
			driver.findElement(By.className("book-now")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//*[@id=\"tabs--1--panel--0\"]/div[1]/div/div[1]/div[3]")).click();
			Thread.sleep(2000);
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,100)");
			driver.findElement(By.className("book-now")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"filterHeader\"]/div[2]/div[2]/div/div[2]/div[2]/div/div/div[2]/div[2]/div[3]/div[1]/div[7]/div/span[1]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@id=\"filterHeader\"]/div[2]/div[2]/div/div[2]/div[2]/div/div/div[2]/div[2]/div[3]/div[2]/div[1]/div/span[1]")).click();
			Thread.sleep(1000);
			 js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	        Thread.sleep(1000);
	        driver.findElement(By.className("promocode-fields")).click();
	        Thread.sleep(1000);
	        js.executeScript("window.scrollTo(document.body.scrollHeight, 0)");
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("input[id='promo code']")).sendKeys("JUMEIRAHONE");
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,150)");
	        Thread.sleep(1000);
	        driver.findElement(By.cssSelector("input[id='IATA Code']")).sendKeys("1234");
	        Thread.sleep(1000);
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	        Thread.sleep(1000);
            driver.findElement(By.className("redesign-button")).click();
	        Thread.sleep(1000);
	     //   js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	      //  Thread.sleep(1000);
	        driver.findElement(By.className("btn-discover-stay")).click();
	       /* Thread.sleep(10000);
	        driver.findElement(By.xpath("//*[@id=\"boooking-header\"]/div[3]/div[1]/div/span/div/div/button/span[2]/img")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("/html/body/div[4]/div/div[1]/div/div/div/div[3]/div[2]/div[4]/div[2]")).click();
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(40,1080)");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//*[@id=\"3\"]/div[2]/div/div[3]/button/span[2]/span[1]")).click();
	        Thread.sleep(3000);
	        js.executeScript("window.scrollBy(0,150)");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//*[@id=\"room\"]/div[6]/div/div/div/div[3]/div[3]/div[1]/div[1]/div[1]/div[2]/div[2]/button")).click();
	        js.executeScript("window.scrollBy(0,200)");
	        Thread.sleep(1000);
	        driver.findElement(By.className("jumeirah-primary-btn")).click();
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,350)");
	        Thread.sleep(3000);
	        js.executeScript("window.scrollBy(0,250)");
	        */

}
}