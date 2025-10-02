package com.OMRBranch.Day11;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day11_U1103 {
private void T1103_Automation() throws InterruptedException {
	// Intilize the browser
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://traininginomr.co.in/");
	JavascriptExecutor script = (JavascriptExecutor) driver;
	WebElement footer = driver.findElement(By.xpath("//span[text()='91- 89399 82288']"));
    script.executeScript("arguments[0].scrollIntoView(true);", footer);
    Thread.sleep(3000);
	WebElement header = driver.findElement(By.xpath("//p[contains(text(),'Unlock your potential with Greens')]"));
	script.executeScript("arguments[0].scrollIntoView(false);", header);
	String text = header.getText();
	String text2 = footer.getText();
	System.out.print("Enter the message here:  "+text);
	System.out.println(" ");
	System.out.println("Enter the contact number: "+text2);
	
	
}
	public static void main(String[] args) throws InterruptedException {
		Day11_U1103 script = new Day11_U1103();
		script.T1103_Automation();

	}

}
