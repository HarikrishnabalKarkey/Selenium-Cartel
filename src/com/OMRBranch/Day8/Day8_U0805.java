package com.OMRBranch.Day8;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day8_U0805 {
private void T0805_Search() throws AWTException, InterruptedException {
	WebDriver drive = new ChromeDriver();
	drive.get("https://www.google.com/");
	drive.manage().window().maximize();
	Robot gemini = new Robot();
	gemini.keyPress(KeyEvent.VK_TAB);
	gemini.keyRelease(KeyEvent.VK_TAB);
	gemini.keyPress(KeyEvent.VK_DOWN);
	gemini.keyRelease(KeyEvent.VK_DOWN);
	Thread.sleep(4000);
	gemini.keyPress(KeyEvent.VK_ENTER);
	gemini.keyRelease(KeyEvent.VK_ENTER);
	WebElement options = drive.findElement(By.xpath("//span[text()='greens omr branch']"));
    options.click();

}
	public static void main(String[] args) throws AWTException, InterruptedException {
    Day8_U0805 google = new Day8_U0805();
    google.T0805_Search();

	}

}
