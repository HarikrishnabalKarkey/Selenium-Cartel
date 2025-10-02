package com.OMRBranch.Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day7_U0705 {
private void T0705_Meesho() {
	WebDriver drive = new ChromeDriver();
	drive.get("https://www.meesho.com");
	drive.manage().window().maximize();
	WebElement homeappliances = drive.findElement(By.xpath("//span[text()='Home & Kitchen']"));
    Actions act = new Actions(drive);
    act.moveToElement(homeappliances).perform();
    WebElement allDecor = drive.findElement(By.xpath("//p[text()='All Home Decor']"));
    allDecor.click();
    
    
}
	public static void main(String[] args) {
		Day7_U0705 shopping = new Day7_U0705();
		 shopping.T0705_Meesho();

	}

}
