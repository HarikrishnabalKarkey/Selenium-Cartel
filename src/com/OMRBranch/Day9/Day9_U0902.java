package com.OMRBranch.Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day9_U0902 {
	private void T0902_Google() throws InterruptedException {
		WebDriver drive = new ChromeDriver();
		drive.get("https://www.google.com");
		WebElement search = drive.findElement(By.xpath("//textarea[@autocomplete='off']"));
		Actions act = new Actions(drive);
		Thread.sleep(3000);
		act.keyDown(Keys.DOWN).sendKeys(search,"greenstechnologyomrbranch").perform();
	act.keyUp(Keys.DOWN);
	act.keyDown(Keys.ENTER);	
	act.keyUp(Keys.ENTER);
		
		
		
		
		
	}
	public static void main(String[] args) throws InterruptedException {
		Day9_U0902 google = new Day9_U0902();
		google.T0902_Google();
	}

}
