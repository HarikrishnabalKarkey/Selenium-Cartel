package com.OMRBranch.Day2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day2_U0210 {
private void T0210_FaceBook() {
	WebDriver meta = new ChromeDriver();
	meta.get("https://www.facebook.com/");
	WebElement username = meta.findElement(By.id("email"));
	username.sendKeys("greenstechchennaiomr@gmail.com");
	WebElement  password = meta.findElement(By.id("pass"));
	password.sendKeys("Greens@123");
}
public static void main(String[] args) {
	Day2_U0210 meta = new Day2_U0210();
	meta.T0210_FaceBook();
}
}
