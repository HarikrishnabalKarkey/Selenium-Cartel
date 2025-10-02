package com.OMRBranch.Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4_U0406 {
private void T0406_Selenium() {
	WebDriver content= new ChromeDriver();
    content.get("https://traininginomr.co.in/");
    WebElement element = content.findElement(By.xpath("//h4[text()='Selenium Course']"));
    String text = element.getText();
    System.out.println(text);
    WebElement element2 = content.findElement(By.xpath("(//span[text()='120 Hours'])[1]"));
    String text2 = element2.getText();
    System.out.println(text2);
}
	public static void main(String[] args) {
		Day4_U0406 selenium = new Day4_U0406();
		selenium.T0406_Selenium();

	}

}
