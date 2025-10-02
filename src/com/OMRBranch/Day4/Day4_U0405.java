package com.OMRBranch.Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4_U0405 {
private void T0405_Greens() {
	WebDriver content= new ChromeDriver();
    content.get("https://traininginomr.co.in/");
    WebElement courses = content.findElement(By.xpath("//h1[text()='IT Courses In Chennai']"));
    String text = courses.getText();
    System.out.println(text);
}
	public static void main(String[] args) {
		Day4_U0405 greens = new Day4_U0405();
		greens.T0405_Greens();
	}

}
