 package com.OMRBranch.Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U0303 {
private void T0303_Facebook() {
	WebDriver facebook = new ChromeDriver();
    facebook.get("https://www.facebook.com/");
    WebElement address = facebook.findElement(By.xpath("//input[@type='text']"));
    address.sendKeys("Bal_karkey");
    WebElement password = facebook.findElement(By.xpath("//input[@type='password']"));
    password.sendKeys("HV2154");
    WebElement login = facebook.findElement(By.xpath("//button[@value='1']"));
    login.click();
} 
	public static void main(String[] args) {
		Day3_U0303 facebook = new Day3_U0303();
		facebook.T0303_Facebook();

	}

}
