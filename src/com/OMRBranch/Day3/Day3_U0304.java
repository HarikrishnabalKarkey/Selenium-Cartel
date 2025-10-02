package com.OMRBranch.Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U0304 {
private void T0304_TourPlan() {
	WebDriver vacation = new ChromeDriver();
	vacation.get("https://www.cleartrip.com/");
	WebElement otp = vacation.findElement(By.xpath("//input[@id='mobile']"));
	otp.sendKeys("9345817026");
	WebElement booking = vacation.findElement(By.xpath("//button[@class='sc-dAlyuH hzVhEm flex-1']"));
	booking.click();
	WebElement from = vacation.findElement(By.xpath("//input[@placeholder='Where from?']"));
	from.sendKeys("BLR - Bengaluru, IN");

}
	public static void main(String[] args) {
		Day3_U0304 tour = new Day3_U0304();
		tour.T0304_TourPlan();
		
	
	}

}
