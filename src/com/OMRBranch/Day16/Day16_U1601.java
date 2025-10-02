package com.OMRBranch.Day16;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day16_U1601 {
private void T1601_Course_content() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://greenstech.in/selenium-course-content.html");
	WebElement FrameWork = driver.findElement(By.id("heading304"));
	FrameWork.click();
	WebElement Junit = driver.findElement(By.xpath("(//a[@title='Test papers training in chennai'])[45]"));
	Junit.click();
	String parent = driver.getWindowHandle();
	System.out.println("Parent Id: "+parent);
	Set<String> child = driver.getWindowHandles();
	System.out.println("Child Id: "+child);
	for (String particularWindow : child) {
		if (!parent.equals(particularWindow)) {
			driver.switchTo().window(particularWindow);
		}
	}
	WebElement Content = driver.findElement(By.xpath("//pre[contains(text(),'What does ')]"));
	String text = Content.getText();
	System.out.println(text);
}
	public static void main(String[] args) {
		Day16_U1601 papers = new Day16_U1601();
		papers.T1601_Course_content();

	}

}
