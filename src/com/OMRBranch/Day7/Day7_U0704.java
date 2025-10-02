package com.OMRBranch.Day7;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day7_U0704 {
public static void main(String[] args) {
	WebDriver kart =  new ChromeDriver();
	kart.get("https://www.flipkart.com/");
	kart.manage().window().maximize();
	WebElement fashion = kart.findElement(By.xpath("//span[text()='Fashion']"));
	Actions act = new Actions(kart);
	act.moveToElement(fashion).perform();
	WebElement kids = kart.findElement(By.xpath("//a[text()='Kids']"));
	act.moveToElement(kids).perform();
	WebElement Tshirts = kart.findElement(By.xpath("//a[text()='Boys & Girls Tshirts']"));
	Tshirts.click();
	WebElement text = kart.findElement(By.xpath("//a[text()='Roadster T-shirts']"));
	String domProperty_text = text.getDomProperty("value");
	System.out.println("Enter the Text: "+domProperty_text);
}
}
