package com.OMRBranch.Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day2_U204 {
private void T0204_Instagram() {
	WebDriver instagram = new ChromeDriver();
	instagram.get("https://www.instagram.com/");
	//Relative path syntax
	// //tagname[@attribute_name = attribute_value]
	WebElement length= instagram.findElement(By.xpath("//input[@maxlength='75']"));
	length.sendKeys("Bal_Karkey");
	WebElement password = instagram.findElement(By.xpath("//input[@type='password']"));
	password.sendKeys("hari9345817026");
	WebElement login = instagram.findElement(By.xpath("(//div[@class='x9f619 xjbqb8w x78zum5 x15mokao x1ga7v0g x16uus16 xbiv7yw x1xmf6yo x1e56ztr x11hdunq x11gldyt x1n2onr6 x1plvlek xryxfnj x1c4vz4f x2lah0s xdt5ytf xqjyukv x1qjc9v5 x1oa3qoh x1nhvcw1'])[1]"));
    login.click();
}
	public static void main(String[] args) {
		Day2_U204 socialmedia = new Day2_U204();
		socialmedia.T0204_Instagram();
	}

}
