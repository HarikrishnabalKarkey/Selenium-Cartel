package com.OMRBranch.Day2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day2_U0209 {
private void T0209_snapdeal() {
	WebDriver snap = new ChromeDriver();
	snap.get("https://www.snapdeal.com/");
	WebElement element = snap.findElement(By.name("keyword"));
    element.sendKeys("Books");
}
	public static void main(String[] args) {
		Day2_U0209 snaps = new Day2_U0209();
		snaps.T0209_snapdeal();

	}

}
