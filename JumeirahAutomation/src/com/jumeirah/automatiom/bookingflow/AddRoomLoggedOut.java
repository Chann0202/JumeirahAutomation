package com.jumeirah.automatiom.bookingflow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AddRoomLoggedOut {
	 @Test
		public void main() throws InterruptedException {
			// TODO Auto-generated method stub

			WebDriver driver=new ChromeDriver();
			driver.get("https://www.jumeirah.com/en");
			driver.manage().window().maximize();
			Thread.sleep(10000);
			driver.findElement(By.className("book-now")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//*[@id=\"tabs--1--panel--0\"]/div[1]/div/div[1]/div[3]")).click();
			Thread.sleep(2000);
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,150)");
			driver.findElement(By.className("add-another-room")).click();
			//JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,100)");
			Thread.sleep(2000);
			driver.findElement(By.className("remove-room-cta")).click();
			Thread.sleep(2000);
			driver.findElement(By.className("add-another-room")).click();
			Thread.sleep(2000);
			js.executeScript("window.scrollBy(0,300)");
			Thread.sleep(2000);
			driver.findElement(By.className("book-now")).click();
			Thread.sleep(2000);
			js.executeScript("window.scrollBy(0,-400)");
			Thread.sleep(5000);
			driver.findElement(By.xpath("//*[@id=\"filterHeader\"]/div[2]/div[2]/div/div[2]/div[2]/div/div/div[2]/div[2]/div[3]/div[1]/div[7]/div/span[1]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@id=\"filterHeader\"]/div[2]/div[2]/div/div[2]/div[2]/div/div/div[2]/div[2]/div[3]/div[2]/div[1]/div/span[1]")).click();
			Thread.sleep(2000);
			js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	        Thread.sleep(1000);
	        driver.findElement(By.className("btn-discover-stay")).click();
	        Thread.sleep(30000);
	        js.executeScript("window.scrollBy(0,420)");
	        Thread.sleep(10000);
	        /* driver.findElement(By.xpath("//*[@id=\"boooking-header\"]/div[3]/div[1]/div/span/div/div/button/span[2]/img")).click();
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("/html/body/div[4]/div/div[1]/div/div/div/div[3]/div[2]/div[4]/div[1]")).click();
	        Thread.sleep(5000);*/
	        driver.findElement(By.xpath("//*[@id=\"0\"]/div[2]/div/div[3]/button/span[2]/span[1]")).click();
	        Thread.sleep(3000);
	        js.executeScript("window.scrollBy(0,250)");
			Thread.sleep(2000);
	       // driver.findElement(By.className("jumeirah-primary-btn")).click();
	       // Thread.sleep(2000);
	        driver.findElement(By.xpath("//*[@id=\"room\"]/div[6]/div/div/div/div[3]/div[3]/div[1]/div[2]/div[1]/div[2]/div[2]/button")).click();
	        Thread.sleep(3000);
	        js.executeScript("window.scrollBy(0,250)");
	        Thread.sleep(3000);
	        driver.findElement(By.className("jumeirah-primary-btn")).click();
	        Thread.sleep(2000);
	        js.executeScript("window.scrollBy(0,400)");
	        Thread.sleep(2000);
	       // js.executeScript("window.scrollBy(0,-100)");
	        //Thread.sleep(3000);
	        //driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div[4]/div/div[3]/div/div[2]/div[4]/span[3]")).click();
	       // Thread.sleep(3000);
	        driver.findElement(By.xpath("//*[@id=\"1\"]/div[2]/div/div[3]/button/span[2]/span[1]")).click();
	        Thread.sleep(1000);
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//*[@id=\"room\"]/div[6]/div/div/div/div[4]/div[3]/div[1]/div[2]/div[1]/div[2]/div[2]/button")).click();
	        Thread.sleep(1000);
	        js.executeScript("window.scrollBy(0,250)");
	        Thread.sleep(1000);
	        driver.findElement(By.className("jumeirah-primary-btn")).click();
	        Thread.sleep(2000);
	        js.executeScript("window.scrollBy(0,300)");
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div[4]/div/div[3]/div/div[2]/div[4]/span[3]")).click();
}
}
