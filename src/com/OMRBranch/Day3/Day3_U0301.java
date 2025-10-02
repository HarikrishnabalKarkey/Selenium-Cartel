package com.OMRBranch.Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U0301 {
private void T0301_training() {
	WebDriver greenstech = new ChromeDriver();
	greenstech.get("https://www.omrbranch.com/apitestingtraininginchennaiomr/");
	WebElement gender = greenstech.findElement(By.xpath("//input[@id='male']"));
	gender.click();
	WebElement hobbies = greenstech.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	hobbies.click();
}
private void T0301_RefreshFunction() {
	WebDriver greenstech = new ChromeDriver();
	greenstech.get("https://www.omrbranch.com/apitestingtraininginchennaiomr/");
	WebElement gender = greenstech.findElement(By.xpath("//input[@id='male']"));
	gender.click();
	WebElement hobbies = greenstech.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	hobbies.click();
    WebElement button= greenstech.findElement(By.xpath("//button[@id='Button1']"));
    button.click();
}
	public static void main(String[] args) {
		Day3_U0301 training = new Day3_U0301();
		training.T0301_training();
		Day3_U0301 refresh = new Day3_U0301();
		refresh.T0301_RefreshFunction();

	}

}
