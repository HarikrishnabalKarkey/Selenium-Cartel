package com.OMRBranch.Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day2_U0206 {
private void T0206_Google() {
	WebDriver google  = new ChromeDriver();
	google.get("https://www.google.com/");
	WebElement element = google.findElement(By.name("q"));
	element.sendKeys("Greens Tech OMR Branch");
	

}
	public static void main(String[] args) {
    Day2_U0206 google = new Day2_U0206();
    google.T0206_Google();

	}

}
