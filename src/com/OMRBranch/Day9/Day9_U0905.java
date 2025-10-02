package com.OMRBranch.Day9;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day9_U0905 {
		private void T0905_PastDate() throws InterruptedException {
			WebDriver drive = new ChromeDriver();
			drive.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
			drive.manage().window().maximize();
			Actions act = new Actions(drive);
			WebElement pastDate = drive.findElement(By.xpath("//button[contains(text(),'Right click')]"));
			act.contextClick(pastDate).perform();
			Thread.sleep(Duration.ofSeconds(5));
			Alert alert = drive.switchTo().alert();
			alert.sendKeys("02/07/2025");
			String text = alert.getText();
			System.out.println("Enter the text in the Pop-up: "+text);
			alert.dismiss();
			
			
			
			
			
			
			
			
	}
public static void main(String[] args) throws InterruptedException {
	Day9_U0905 past = new Day9_U0905();
	past.T0905_PastDate();
}
	}
