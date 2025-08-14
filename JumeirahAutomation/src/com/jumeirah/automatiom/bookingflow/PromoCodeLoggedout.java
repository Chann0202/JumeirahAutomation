package com.jumeirah.automatiom.bookingflow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.jumeirah.jcom.automation.constants.CommonConstants;

public class PromoCodeLoggedout {
	@Test
	public void main() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get(CommonConstants.PROD_URL);
		driver.manage().window().maximize();
		Thread.sleep(10000);
		driver.findElement(By.className("book-now")).click();
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,100)");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div[4]/div/div[2]/div[2]/div/div/div[2]/div/div[2]/div[2]/div[1]/div/div[3]/div")).click();
		Thread.sleep(2000);
		//JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,100)");
		driver.findElement(By.className("book-now")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"filterHeader\"]/div[2]/div[2]/div/div[2]/div[2]/div/div/div[2]/div[2]/div[3]/div[1]/div[7]/div/span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"filterHeader\"]/div[2]/div[2]/div/div[2]/div[2]/div/div/div[2]/div[2]/div[3]/div[2]/div[6]/div/span[1]")).click();
		Thread.sleep(1000);
		 js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(1000);
        driver.findElement(By.className("promocode-fields")).click();
        Thread.sleep(1000);
        js.executeScript("window.scrollTo(document.body.scrollHeight, 0)");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input[id='promo code']")).sendKeys("JFLAVOURS");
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
        
	}

}
