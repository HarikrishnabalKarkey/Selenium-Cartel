package com.OMRBranch.Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day2_U0201 {

	public static void main(String[] args) {
		WebDriver Greens = new ChromeDriver();
		Greens.get("https://www.omrbranch.com/");
		WebElement element = Greens.findElement(By.id("email"));
		element.sendKeys("greenstechchennaiomr@gmail.com");
		WebElement element2 = Greens.findElement(By.id("pass"));
        element2.sendKeys("Greens@123");		
		

	}

}
