package com.OMRBranch.Day4;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4_U0402 {
private void T0402_APItesting() throws NoSuchElementException {
	WebDriver API = new ChromeDriver();
    API.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
    WebElement time = API.findElement(By.xpath("//h2[text()='Register - 2025-6-23 14:2:11']"));
    String date = time.getText();
    System.out.println(date);
}
	public static void main(String[] args) throws NoSuchElementException {
	Day4_U0402 APITesting = new Day4_U0402();
	APITesting.T0402_APItesting();
	}

}
