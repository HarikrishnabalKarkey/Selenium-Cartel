package com.OMRBranch.Day16;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day16_U1602 {
private void T1602_CoreJava() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://greenstech.in/selenium-course-content.html");
	WebElement coreJava = driver.findElement(By.xpath("//div[@title='Core Java Test Papers']"));
	coreJava.click();
	WebElement ControlStatement = driver.findElement(By.xpath("(//a[@target='_blank'])[163]"));
	ControlStatement.click();
	String Parent = driver.getWindowHandle();
	System.out.println("Parent Id: "+Parent);
	Set<String> child = driver.getWindowHandles();
	System.out.println("Child Id: "+child);
	for (String eachwindow : child) {
		if (!Parent.equals(child)) {
			driver.switchTo().window(eachwindow);
		}
	} 
	WebElement content = driver.findElement(By.xpath("//pre[@style='word-wrap: break-word; white-space: pre-wrap;']"));
	String text = content.getText();
	System.out.println(text);
}
	public static void main(String[] args) {
    Day16_U1602 core = new Day16_U1602();
    core.T1602_CoreJava();

	}

}
