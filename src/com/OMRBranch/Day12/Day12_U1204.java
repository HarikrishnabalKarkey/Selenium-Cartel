package com.OMRBranch.Day12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day12_U1204 {
private void T1204_Testing() throws InterruptedException {
	WebDriver Greens = new ChromeDriver();
	Greens.manage().window().maximize();
	Greens.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
	
    WebElement year = Greens.findElement(By.id("dob"));
    Select DOB = new Select(year);
    DOB.selectByValue("1994");
    boolean multiple = DOB.isMultiple();
    System.out.println("The Dropdown is Multiple: "+multiple);
    WebElement month = Greens.findElement(By.id("months"));
    Select Months = new Select(month);
    boolean multiple2 = Months.isMultiple();
    System.out.println("The Dropdown is Multiple: "+multiple2);
    Months.selectByIndex(5);
    WebElement days = Greens.findElement(By.id("days"));
    Select day = new Select(days);
    day.selectByIndex(1);
    boolean multiple3 = day.isMultiple();
    System.out.println("The Dropdown is Multiple: "+multiple3);
    Thread.sleep(7000);
    DOB.deselectAll();
    Months.deselectAll();
    day.deselectAll();
    
}
	public static void main(String[] args) throws InterruptedException {
	Day12_U1204 testing = new Day12_U1204();
	testing.T1204_Testing();

	}

}
