package com.OMRBranch.Day8;

import org.openqa.selenium.By;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day8_U0802 {

	public static void main(String[] args) throws UnhandledAlertException, InterruptedException {
		WebDriver drive = new ChromeDriver();
		drive.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		drive.manage().window().maximize();
		//WebElement presentdate = drive.findElement(By.xpath("//button[text()='Click to see current date']"));
		//presentdate.click();
		//Thread.sleep(5000);
		Actions act = new Actions(drive);
		//WebElement futuredate = drive.findElement(By.xpath("//button[contains(text(),'Double click')]"));
		//act.doubleClick(futuredate).perform();
		//Thread.sleep(5000);
		WebElement pastDate = drive.findElement(By.xpath("//button[contains(text(),'Right click')]"));
		act.contextClick(pastDate).perform();
	}

}
