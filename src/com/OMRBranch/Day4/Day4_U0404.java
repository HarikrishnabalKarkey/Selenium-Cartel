package com.OMRBranch.Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4_U0404 {
private void T0404_Selenium() {
	WebDriver java= new ChromeDriver();
    java.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
    WebElement text = java.findElement(By.xpath("//h4[text()='Section 1']"));
    String text2 = text.getText();
    System.out.println(text2);
}
	public static void main(String[] args) {
		Day4_U0404 selenium = new Day4_U0404();
		selenium.T0404_Selenium();

	}

}
