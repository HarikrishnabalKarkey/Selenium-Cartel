package com.OMRBranch.Day12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day12_U1203 {
private void T1203_APITesting() throws InterruptedException {
	WebDriver Greens = new ChromeDriver();
	Greens.manage().window().maximize();
	Greens.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
    WebElement Countries = Greens.findElement(By.id("country-list"));
    Select country = new Select(Countries);
    country.selectByVisibleText("Australia");
    Thread.sleep(3000);
    country.selectByVisibleText("New Zealand");
    Thread.sleep(3000);
    WebElement firstSelectedOption = country.getFirstSelectedOption();
    String text = firstSelectedOption.getText();
    System.out.println("The Country you have selected is: "+text);
    if (text.equals("Australia")) {
		System.out.println("you are from "+text);
		System.out.println("Welcome to our country mate. ");
		System.out.println("G'day, mate! How ya goin'?");
	} else if (text.equals("New Zealand")){
		System.out.println("you are from "+text);
		System.out.println("Welcome to our country mate. ");
		System.out.println("G'day, mate! How ya goin'?");
		System.out.println("Can I call you as Kiwi mate.");
	}
	else {
		 System.out.println("Sorry can you mention your country.");
	}
}
	public static void main(String[] args) throws InterruptedException {
		Day12_U1203 API = new Day12_U1203();
		 API.T1203_APITesting();

	}

}
