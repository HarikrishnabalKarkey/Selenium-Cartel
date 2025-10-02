package com.OMRBranch.Day2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day2_U0207 {
private void T0207_ICICI() {
	WebDriver bank  = new ChromeDriver();
	bank.get("https://www.icicibank.com/");
	WebElement search = bank.findElement(By.id("search-chatInput"));
	search.sendKeys("Eduaction Loan");
}
	public static void main(String[] args) {
	Day2_U0207 banking = new Day2_U0207();
	banking.T0207_ICICI();
	}

}
