package com.OMRBranch.Day10;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day10_U0103 {

	public static void main(String[] args) throws IOException {
		WebDriver bus  = new ChromeDriver();
	    bus.get("https://www.redbus.in/");
	    bus.manage().window().maximize();
	    WebElement module = bus.findElement(By.xpath("//div[@class='searchWidget___0961a0 ']"));
	    File temporary = module.getScreenshotAs(OutputType.FILE);
	    System.out.println("Enter the temporary location: "+temporary);
	    File destination = new File(System.getProperty("user.dir")+"\\Screenshot_Library\\\\Redbus_module.png");
	    FileUtils.copyFile(temporary, destination);
	    System.out.println("Enter the Eclipse location"+destination);
	    
	    
	}

}
