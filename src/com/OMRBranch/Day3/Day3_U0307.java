package com.OMRBranch.Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U0307 {
private void T0307_swiggy() {
	WebDriver kart = new ChromeDriver();
    kart.get("https://www.swiggy.com/register");
    WebElement goback = kart.findElement(By.xpath("//a[@class='GenericNotFound__btn']"));
    goback.click();
    WebElement location = kart.findElement(By.xpath("//input[@type='text']"));
    location.sendKeys("Dindigul");
}
	public static void main(String[] args) {
		Day3_U0307 swiggy = new Day3_U0307();
		swiggy.T0307_swiggy();

	}

}
