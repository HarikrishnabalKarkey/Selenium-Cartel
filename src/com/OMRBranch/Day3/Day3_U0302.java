package com.OMRBranch.Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U0302 {
private void T0302_Amazon() {
	WebDriver amazon = new ChromeDriver();
    amazon.get("https://www.amazon.in/");
    WebElement search = amazon.findElement(By.xpath("//input[@type='text']"));
    search.sendKeys("Iphone");
}
	public static void main(String[] args) {
	Day3_U0302 bezos = new Day3_U0302();
	bezos.T0302_Amazon();

	}

}
