package com.OMRBranch.Day16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day16_U1603 {
private void T1603_amazon() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
    WebElement Search = driver.findElement(By.xpath("//input[@type='text']"));
	Search.sendKeys("Iphone 16",Keys.ENTER);
	WebElement Option = driver.findElement(By.xpath("//span[text()='pro max']"));
	Option.click();
	WebElement context = driver.findElement(By.xpath("(//span[text()='72,400'])[1]"));
	Actions act = new Actions(driver);
	act.contextClick(context).perform();
}
	public static void main(String[] args) {
		Day16_U1603 amazon = new Day16_U1603();
		amazon.T1603_amazon();
		
	}

}
