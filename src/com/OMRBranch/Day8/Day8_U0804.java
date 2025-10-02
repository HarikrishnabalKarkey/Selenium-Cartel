package com.OMRBranch.Day8;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day8_U0804 {
private void T0804_Amazon() throws AWTException, InterruptedException {
	WebDriver drive = new ChromeDriver();
	drive.get("https://www.amazon.in/");
	drive.manage().window().maximize();
	WebElement hello = drive.findElement(By.xpath("//span[text()='Hello, sign in']"));
	Actions act = new Actions(drive);
	act.moveToElement(hello).perform();
	WebElement Sign_in = drive.findElement(By.xpath("//span[text()='Sign in']"));
    Sign_in.click();
    Robot alexa = new Robot();
    alexa.keyPress(KeyEvent.VK_DOWN);
    alexa.keyRelease(KeyEvent.VK_DOWN);
	Thread.sleep(5000);
	alexa.keyPress(KeyEvent.VK_ENTER);
	alexa.keyRelease(KeyEvent.VK_ENTER);
	
	
	
	
	
	
}
	public static void main(String[] args) throws AWTException, InterruptedException {
		Day8_U0804 amazon = new Day8_U0804();
		amazon.T0804_Amazon();

	}

}

