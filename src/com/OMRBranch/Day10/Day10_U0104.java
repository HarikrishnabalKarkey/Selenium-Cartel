package com.OMRBranch.Day10;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day10_U0104 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver flipkart = new ChromeDriver();
	    flipkart.get("https://www.flipkart.com/");
	    flipkart.manage().window().maximize();
	    Thread.sleep(5000);
	    Actions act = new Actions(flipkart);
	    WebElement loginaction = flipkart.findElement(By.xpath("//span[text()='Login']"));
	    act.moveToElement(loginaction).perform();
	    WebElement login = flipkart.findElement(By.xpath("//span[text()='Sign Up']"));
	    login.click();
	    WebElement  loginbar = flipkart.findElement(By.xpath("//input[@maxlength='10']"));
	    loginbar.sendKeys("9345817026");
	    WebElement login_module = flipkart.findElement(By.xpath("//div[@class='Sm1-5F col col-3-5']"));
	    File module = login_module.getScreenshotAs(OutputType.FILE);
	    System.out.println("Enter the temporary Location: "+module);
	    File Destination = new File(System.getProperty("user.dir")+"\\Screenshot_Library\\\\Flipkart.png");
	    FileUtils.copyFile(module, Destination);
	    System.out.println("Enter the Eclipse Location: "+Destination);
	    
	    
	    
	    
	    
	    

	}

}
