package com.jumeirah.automatiom.bookingflow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.jumeirah.jcom.automation.constants.CommonConstants;

public class AddRoomLoggedIn {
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
			js.executeScript("window.scrollBy(0,150)");
			Thread.sleep(2000);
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
	        js.executeScript("window.scrollBy(0,200)");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//*[@id=\"room\"]/div[6]/div/div/div/div[3]/div[3]/div[1]/div[1]/div[1]/div[2]/div[2]/button")).click();
	        Thread.sleep(3000);
	        js.executeScript("window.scrollBy(0,250)");
	        Thread.sleep(3000);
	        driver.findElement(By.className("jumeirah-primary-btn")).click();
	        Thread.sleep(2000);
	        js.executeScript("window.scrollBy(0,500)");
	        Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@type='button' and contains(@class, 'custom_button_add') and text()='Continue to Payment']"
			  )).click();
			 js.executeScript("window.scrollBy(0,500)");
		     Thread.sleep(2000);
		     driver.findElement(By.xpath("//button[@class='dropbtn custom-input-label' and text()='Country']")).click();
		     Thread.sleep(2000);
		     driver.findElement(By.xpath("//*[@id=\"code-dropdown-with-search\"]/span[3]")).click();
		        Thread.sleep(2000);
		     driver.findElement(By.xpath("\r\n"
		     		+ "//label[@for='* I will present a valid ID during check in']/span[@class='custom-radio-label']\r\n")).click();
		     Thread.sleep(2000);
		     driver.findElement(By.xpath("//label[contains(@for, 'I have read and agree')]/span[@class='custom-radio-label']")).click();
		     Thread.sleep(2000);
		     driver.findElement(By.xpath("//button[@type='button' and contains(@class, 'custom_button') and text()='Complete your reservation']\r\n"
		     )).click();
		     Thread.sleep(2000);
		     // Not continuing with the booking, since we are using production environment. Hence we are stopping the execution
		     driver.close();
	}
}
