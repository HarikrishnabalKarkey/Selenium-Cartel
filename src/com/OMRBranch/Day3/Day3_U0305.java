package com.OMRBranch.Day3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U0305 {
private void T0305_snapdeal() throws InterruptedException {
	WebDriver snap= new ChromeDriver();
	snap.get("https://www.snapdeal.com/");
    WebElement search = snap.findElement(By.xpath("(//input[@name='keyword'])[1]"));
    search.sendKeys("Books");
    Thread.sleep(Duration.ofSeconds(6));
    WebElement button = snap.findElement(By.xpath("//span[@class ='searchTextSpan']"));
    button.click();
}
	public static void main(String[] args) throws InterruptedException {
	Day3_U0305 snaps = new Day3_U0305();
	snaps.T0305_snapdeal();
	}

}
