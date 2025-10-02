package com.OMRBranch.Day9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day9_U0901 {
	private void T0901_Amazon() throws InterruptedException {
		WebDriver drive = new ChromeDriver();
		drive.get("https://www.amazon.in/");
		WebElement search = drive.findElement(By.xpath("//input[@type='text']"));
		Thread.sleep(Duration.ofSeconds(5));
		Actions act = new Actions(drive);
		act.keyDown(Keys.DOWN).sendKeys(search,"Mobiles").keyUp(Keys.UP).perform();
		act.keyDown(Keys.ENTER);
		act.keyUp(Keys.ENTER);
		
		
		
		
		
		
	}
	public static void main(String[] args) throws InterruptedException {
		Day9_U0901 amazon = new Day9_U0901();
		amazon.T0901_Amazon();

	}

}
