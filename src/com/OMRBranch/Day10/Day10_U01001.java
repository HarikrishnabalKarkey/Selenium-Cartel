package com.OMRBranch.Day10;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day10_U01001 {

	public static void main(String[] args) throws IOException {
		WebDriver drive = new ChromeDriver();
		drive.get("https://www.amazon.in/");
		drive.manage().window().maximize();
		TakesScreenshot shot = (TakesScreenshot)drive;
		File source = shot.getScreenshotAs(OutputType.FILE);
		System.out.println("Enter the Temporary location: "+source);
		File destination = new File("C:\\Users\\harik\\eclipse-workspace\\.metadata.Selenium_Webdriver\\OMRBranchSeleniumTasks_HariKrishnaBal\\Screenshot_Library\\Amazon.png");
        FileUtils.copyFile(source, destination);
        System.out.println("Enter the Eclipse location: "+destination);
		
		
		
		
		
		
		
		
		
		
	}

}
