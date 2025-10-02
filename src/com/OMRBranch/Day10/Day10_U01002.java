package com.OMRBranch.Day10;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day10_U01002 {

	public static void main(String[] args) throws IOException {
		WebDriver instagram = new ChromeDriver();
		instagram.get("https://www.instagram.com/");
		instagram.manage().window().maximize();
		WebElement username = instagram.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys("bal_karkey");
		WebElement password = instagram.findElement(By.xpath("//input[@type='password']"));
		password.sendKeys("hari9345817026");
		File screenshotAs = username.getScreenshotAs(OutputType.FILE);
		System.out.println("Enter the temporary loaction"+screenshotAs);
		File destination = new File(System.getProperty("user.dir")+"\\Screenshot_Library\\\\Instagram.png");
		FileUtils.copyFile(screenshotAs, destination);
		System.out.println("Enter the Eclipse location: "+destination);
		File screenshotAs2 = password.getScreenshotAs(OutputType.FILE);
		System.out.println("Enter the temporary loaction"+screenshotAs2);
		File destination_passkey = new File(System.getProperty("user.dir")+"\\Screenshot_Library\\\\Instagram_password.png");
		FileUtils.copyFile(screenshotAs2, destination_passkey);
		System.out.println("Enter the Eclipse loaction"+destination_passkey);
		WebElement module = instagram.findElement(By.xpath("//div[@class='x5n08af x78zum5 xdt5ytf x1iyjqo2 xl56j7k x7qam4e x14vqqas x15lw1kp x1dc814f x1owpceq xh8yej3']"));
		File modules = module.getScreenshotAs(OutputType.FILE);
		System.out.println("Enter the temporary loaction"+modules);
		File module_destination = new File(System.getProperty("user.dir")+"\\Screenshot_Library\\\\Instagram_login.png");
		FileUtils.copyFile(modules, module_destination);
		System.out.println("Enter the Eclipse loaction"+module_destination);
		
		
		
		
		
		
		
		
		
		
	}

}
