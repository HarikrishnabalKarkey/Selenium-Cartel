package com.OMRBranch.Day8;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day8_U0801 {
private void T0801_CntextClick()throws NoSuchElementException  {
	WebDriver drive = new ChromeDriver();
	drive.get("https://www.google.com/");
	WebElement images = drive.findElement(By.xpath("//a[text()='Images']"));
	Actions act = new Actions(drive);
	act.contextClick(images).perform();

}
	public static void main(String[] args) throws NoSuchElementException {
		Day8_U0801 click = new Day8_U0801();
		click.T0801_CntextClick();

	}

}
