package com.OMRBranch.RevisitingTopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus_Prod_Testing {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.in/");
        driver.findElement(By.xpath("//div[text()='From']")).sendKeys("Dindigul");
		driver.findElement(By.xpath("//div[text()='To']")).sendKeys("Bangalore");
		driver.findElement(By.xpath("//button[text()='Tomorrow']")).click();
		driver.findElement(By.xpath("//button[text()='Search buses']")).click();
		
	}

}
