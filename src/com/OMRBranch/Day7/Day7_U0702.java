package com.OMRBranch.Day7;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day7_U0702 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
        WebElement courses = driver.findElement(By.xpath("//a[text()='Courses ']"));
		Actions act = new Actions(driver);
		act.moveToElement(courses).perform();
		WebElement selenium = driver.findElement(By.xpath("(//a[text()='Selenium'])[1]"));
		act.moveToElement(selenium).perform();
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("greenstechchennaiomr@gmail.com");
		WebElement password = driver.findElement(By.xpath("//input[@id='pass']"));
		password.sendKeys("Greens@123");
		WebElement loginbtn = driver.findElement(By.xpath("//button[@value='login']"));
		loginbtn.click();
		String domPropertyemail = email.getDomProperty("value");
		System.out.println("Enter the User Id: "+domPropertyemail);
	}

}
