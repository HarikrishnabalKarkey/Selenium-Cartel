package com.OMRBranch.Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day2_U0202 {
private void T0202_TrainingInOMR() {
	WebDriver drive = new ChromeDriver();
	drive.get("https://traininginomr.co.in/");
	WebElement name = drive.findElement(By.name("name"));
	name.sendKeys("Hari krishna bal.");
	WebElement phone = drive.findElement(By.name("phone"));
	phone.sendKeys("9345817026");
	WebElement mail = drive.findElement(By.name("email"));
	mail.sendKeys("harikrishnabaldgl@gmail.com");
	

}
	public static void main(String[] args) {
		Day2_U0202 training = new Day2_U0202();
		training.T0202_TrainingInOMR();
	}

}
