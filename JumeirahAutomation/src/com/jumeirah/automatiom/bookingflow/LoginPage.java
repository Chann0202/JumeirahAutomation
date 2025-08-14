package com.jumeirah.automatiom.bookingflow;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
 
public class LoginPage {
    ChromeDriver driver;
 
    @BeforeMethod
    public void startBrowser() throws InterruptedException {
          // Launching Chrome Browser
          ChromeOptions options = new ChromeOptions();
          options.addArguments("--guest");
          driver = new ChromeDriver(options);
          // Launching the Jumeirah Website
          driver.get("https://www.jumeirah.com/en");
          // Maximize the Browser window
          driver.manage().window().maximize();
          Thread.sleep(2000);
    }
 
@Test
    public void TC_001() throws InterruptedException {
          // Clicking on Login button from the home page
           driver.findElement(By.xpath("//*[@id=\"jone-login\"]/div")).click();
           // Entering the values in Username and Password field
           driver.findElement(By.name("userName")).sendKeys("2007434331");
           driver.findElement(By.name("password")).sendKeys("Sairam@0202");
           // clicking on Login button
           driver.findElement(By.xpath("//button[text()='LOG IN']")).click();
           Thread.sleep(5000); 
           //Clicking on Dashboard
           driver.findElement(By.xpath("//a[text()='My dashboard']")).click();      
           //Clicking on Manage Account
           Thread.sleep(2000);
           driver.findElement(By.xpath("//a[text()='Manage Account']")).click();
           Thread.sleep(2000);
           driver.close();
          
}

}
