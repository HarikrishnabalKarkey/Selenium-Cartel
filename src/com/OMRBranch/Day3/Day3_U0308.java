package com.OMRBranch.Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.OMRBranch.Day2.Day2_U0206;

public class Day3_U0308 {
	private void T0206_Google() {
		WebDriver google  = new ChromeDriver();
		google.get("https://www.google.com/");
		WebElement element = google.findElement(By.name("q"));
		element.sendKeys("Greenstechchennai OMR Branch");
		

	}
		public static void main(String[] args) {
	    Day3_U0308 google = new Day3_U0308();
	    google.T0206_Google();

		}

	}


