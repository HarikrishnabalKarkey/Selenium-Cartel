package com.OMRBranch.Day8;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day8_U0803 {
private void T0803_Login() throws AWTException, InterruptedException {
	WebDriver web = new ChromeDriver();
	web.get("https://www.omrbranch.com/");
	web.manage().window().maximize();
	Robot max = new Robot();
	max.keyPress(KeyEvent.VK_TAB);
	max.keyRelease(KeyEvent.VK_TAB);
	max.keyPress(KeyEvent.VK_DOWN);
	max.keyRelease(KeyEvent.VK_DOWN);
	Thread.sleep(5000);
	max.keyPress(KeyEvent.VK_TAB);
	max.keyRelease(KeyEvent.VK_TAB);
	max.keyPress(KeyEvent.VK_DOWN);
		max.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(5000);
		max.keyPress(KeyEvent.VK_ENTER);
		max.keyRelease(KeyEvent.VK_ENTER);
	
	
	

}
	public static void main(String[] args) throws AWTException, InterruptedException {
		Day8_U0803 keys = new Day8_U0803();
		keys.T0803_Login();

	}

}
