package com.OMRBranch.Day3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U0310 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver instagram = new ChromeDriver();
        instagram.get("https://www.instagram.com");
        WebElement username = instagram.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']"));
        username.sendKeys("bal_karkey");
        Thread.sleep(Duration.ofSeconds(6));
        WebElement password = instagram.findElement(By.xpath("//input[@aria-label='Password']"));
        password.sendKeys("H@ri9292");
        
	}

}
