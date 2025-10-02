package com.OMRBranch.Day9;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day9_U0903 {
	private void T0903_SoftwareTesting() throws InterruptedException {
		WebDriver drive = new ChromeDriver();
		drive.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		drive.manage().window().maximize();
		WebElement presentdate = drive.findElement(By.xpath("//button[text()='Click to see current date']"));
		presentdate.click();
		Thread.sleep(Duration.ofSeconds(5));
	    Alert Simple_alert = drive.switchTo().alert();	
	    String text = Simple_alert.getText();
		System.out.println("Enter the text in the Pop-up: "+text);
	    Simple_alert.accept();
	   
		
		
	}

	public static void main(String[] args) throws InterruptedException {
	Day9_U0903 test = new Day9_U0903();
	test.T0903_SoftwareTesting();
	}

}
