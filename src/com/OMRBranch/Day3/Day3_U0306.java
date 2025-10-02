package com.OMRBranch.Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U0306 {
private void T0306_Flipkart() {
	WebDriver flipkart = new ChromeDriver();
    flipkart.get("https://www.flipkart.com/");
    WebElement login = flipkart.findElement(By.xpath("//a[@class='wsejfv']"));
    login.click();
    WebElement  loginbar = flipkart.findElement(By.xpath("//input[@class='r4vIwl BV+Dqf']"));
    loginbar.sendKeys("9345817026");
    WebElement OTP = flipkart.findElement(By.xpath("//button[@class='QqFHMw twnTnD _7Pd1Fp']"));
    OTP.click();
}
	public static void main(String[] args) {
	Day3_U0306 flipkart = new Day3_U0306();
	flipkart.T0306_Flipkart();

	}

}
