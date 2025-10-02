package com.OMRBranch.Day9;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day9_U0904 {
	private void T0904_FutureDate() throws InterruptedException {
		WebDriver drive = new ChromeDriver();
		drive.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		drive.manage().window().maximize();
		Actions act = new Actions(drive);
		WebElement futuredate = drive.findElement(By.xpath("//button[contains(text(),'Double click')]"));
		act.doubleClick(futuredate).perform();
		Thread.sleep(Duration.ofSeconds(5));
		Alert alerts = drive.switchTo().alert();
		String text = alerts.getText();
		System.out.println("Enter the text in the Pop-up: "+text);
		alerts.accept();
		
}
public static void main(String[] args) throws InterruptedException {
	Day9_U0904 Future  = new Day9_U0904();
	Future.T0904_FutureDate();
}
}