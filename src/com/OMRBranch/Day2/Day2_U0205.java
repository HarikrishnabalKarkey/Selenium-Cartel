package com.OMRBranch.Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day2_U0205 {
private void T0205_HDFC() {
	WebDriver netbanking = new ChromeDriver();
	netbanking.get("https://netbanking.hdfcbank.com/netbanking/");
	WebElement UserId = netbanking.findElement(By.xpath("//input[@type='text']"));
	UserId.sendKeys("123456789");

}
	public static void main(String[] args) {
		Day2_U0205 HDFC = new Day2_U0205();
		HDFC.T0205_HDFC();

	}

}
