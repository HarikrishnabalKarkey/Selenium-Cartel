package com.OMRBranch.RevisitingTopics;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScriptExecutor {
public static void main(String[] args) throws IOException {
	WebDriver driverManager = new ChromeDriver();
	driverManager.manage().window().maximize();
	driverManager.get("https://demoqa.com/text-box?utm_source=chatgpt.com");
	TakesScreenshot ts =(TakesScreenshot)driverManager;
	
	JavascriptExecutor js = (JavascriptExecutor)driverManager;
	
	File source = ts.getScreenshotAs(OutputType.FILE);
	System.out.println("Temporary Location: "+source);
	
	File destination = new File(System.getProperty("user.dir")+"\\Screenshot_Library\\\\ChatGpt.png");
	System.out.println("Permanent Location: "+destination);
	FileUtils.copyFile(source, destination);
	
	WebElement userName = driverManager.findElement(By.id("userName"));
    js.executeScript("arguments[0].setAttribute('value','Harikrishnabal')", userName);

    WebElement userEmail = driverManager.findElement(By.id("userEmail"));
    js.executeScript("arguments[0].setAttribute('value','Hari0202@test.com')", userEmail);

    WebElement currentAddress = driverManager.findElement(By.id("currentAddress"));
    js.executeScript("arguments[0].setAttribute('value','Coimbatore')", currentAddress);

    WebElement permanentAddress = driverManager.findElement(By.id("permanentAddress"));
    js.executeScript("arguments[0].setAttribute('value','Dindigul')", permanentAddress);

    WebElement submitBtn = driverManager.findElement(By.id("submit"));
    js.executeScript("arguments[0].click()", submitBtn);
    

    System.out.println("Form filled and submitted successfully.");
}

}

