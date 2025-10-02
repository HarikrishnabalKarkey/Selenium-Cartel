package com.OMRBranch.Day11;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day11_U1102 {
private void T1102_Selenium() throws InterruptedException {
	// Intilize the browser
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://traininginomr.co.in/selenium-courses-in-chennai/");
	JavascriptExecutor scripting = (JavascriptExecutor) driver;
	WebElement scrolldown = driver.findElement(By.xpath("//h2[text()='Phone']"));
    WebElement scrollup = driver.findElement(By.xpath("//span[text()='11']"));
    scripting.executeScript("arguments[0].scrollIntoView(true);", scrolldown);
    Thread.sleep(3000);
    scripting.executeScript("arguments[0].scrollIntoView(false);",scrollup);
    Thread.sleep(2000);
if (scrollup.isDisplayed()==true) {
	WebElement text = driver.findElement(By.xpath("//span[text()='Can’t find a batch you are looking for?']")); 
	String obtain_text = text.getText();
	System.out.println("Enter the Text: "+obtain_text);
	WebElement text2 = driver.findElement(By.xpath("//div[text()='Try two FREE CLASS to see for yourself the quality of training.']"));
	System.out.println("Enter the text: "+text2.getText());	
} 

}
	public static void main(String[] args) throws InterruptedException {
		Day11_U1102 script =new Day11_U1102();
		script.T1102_Selenium();

	}

}
