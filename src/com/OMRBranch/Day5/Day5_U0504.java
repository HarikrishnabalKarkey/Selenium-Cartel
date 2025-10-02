package com.OMRBranch.Day5;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day5_U0504 {
private void T0504_Contact() {
	WebDriver OMR = new ChromeDriver();
    OMR.get("https://www.omrbranch.com/");
    WebElement contact = OMR.findElement(By.xpath("//p[text()=' Please Contact-']"));
	String domProperty = contact.getDomProperty("value");
	boolean enabled = contact.isEnabled();
	if (enabled==true) {
		System.out.println("It is enabled.");
		System.out.println("Enter the Contact Number: "+domProperty);
	}
	else {
		System.out.println("It ain't enabled.");
	}
}
	public static void main(String[] args) {
		Day5_U0504 contact = new Day5_U0504();
		contact.T0504_Contact();

	}

}
