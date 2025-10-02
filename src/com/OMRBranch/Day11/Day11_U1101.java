package com.OMRBranch.Day11;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class Day11_U1101 {
	private void T1101_TrainingOMR() throws InterruptedException {
		// Intilize the browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://traininginomr.co.in/");
		driver.manage().window().maximize();
		JavascriptExecutor script = (JavascriptExecutor) driver;
        WebElement scroll_down = driver.findElement(By.xpath("//h2[text()='Our Branches']"));	
        script.executeScript("arguments[0].scrollIntoView(true);",scroll_down);
        Thread.sleep(3000);
        WebElement scroll_up = driver.findElement(By.xpath("//button[text()='Book Free Demo']"));
        script.executeScript("arguments[0].scrollIntoView(false);",scroll_up);
	
		
		
		
		
	}
 
 
 
	public static void main(String[] args) throws InterruptedException {
		Day11_U1101 training = new Day11_U1101();
		training.T1101_TrainingOMR();

	}

}
