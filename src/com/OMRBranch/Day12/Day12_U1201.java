package com.OMRBranch.Day12;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day12_U1201 {
private void T1201_Greens() throws InterruptedException {
	WebDriver Greens = new ChromeDriver();
	Greens.manage().window().maximize();
	Greens.get("https://www.omrbranch.com/");
    WebElement Signup = Greens.findElement(By.xpath("(//a[@type='text'])[2]"));
	Signup.click();
	Thread.sleep(Duration.ofSeconds(7));
	WebElement Day = Greens.findElement(By.name("day"));
	Select values = new Select(Day);
	values.selectByIndex(2);
	WebElement Month = Greens.findElement(By.name("month"));
	Select value2 = new Select(Month);
	value2.selectByValue("February");
	WebElement Year = Greens.findElement(By.name("year"));
	Select value3 = new Select(Year);
	value3.selectByVisibleText("2004");
}
private void T1202_allMonths() throws InterruptedException {
	WebDriver Greens = new ChromeDriver();
	Greens.manage().window().maximize();
	Greens.get("https://www.omrbranch.com/");
    WebElement Signup = Greens.findElement(By.xpath("(//a[@type='text'])[2]"));
	Signup.click();
	Thread.sleep(Duration.ofSeconds(7));
	WebElement Month = Greens.findElement(By.name("month"));
	Select value2 = new Select(Month);
	List<WebElement> allmonths = value2.getOptions();
	for (int i = 1; i < allmonths.size(); i++) {
		WebElement months = allmonths.get(i);
		String text = months.getText();
		System.out.println("This Month is: "+text);
		
	}
	
	
	
	
	
}
	public static void main(String[] args) throws InterruptedException {
		Day12_U1201 omr = new Day12_U1201();
		omr.T1201_Greens();
		omr.T1202_allMonths();

	}

}
