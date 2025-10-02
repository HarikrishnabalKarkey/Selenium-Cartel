package com.OMRBranch.Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4_U0401 {
private void T0401_GetText() {
	WebDriver OMR = new ChromeDriver();
    OMR.get("https://www.omrbranch.com/");
    WebElement  value = OMR.findElement(By.xpath("//h1[text()='For Joining Automation Course']"));
    System.out.println(value.getText());
    WebElement vlaue2 = OMR.findElement(By.xpath("//p[text()=' Please Contact-']"));
    System.out.println(vlaue2.getText());
}
	public static void main(String[] args) {
		Day4_U0401 text = new Day4_U0401();
		text.T0401_GetText();
	}

}
