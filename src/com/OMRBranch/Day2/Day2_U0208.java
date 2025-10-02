package com.OMRBranch.Day2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day2_U0208 {
private void T0208_Redbus() {
	WebDriver bus  = new ChromeDriver();
    bus.get("https://www.redbus.in/");
    WebElement From = bus.findElement(By.xpath("(//div[@class='placeHolderContainer___17236c'])[1]"));
    From.sendKeys("Bangalore");
    WebElement To = bus.findElement(By.xpath("(//div[@class='placeHolderContainer___17236c'])[2]"));
    To.sendKeys("Dindigul");
    
}
	public static void main(String[] args) {
		Day2_U0208 redbus = new Day2_U0208();
		redbus.T0208_Redbus();

	}

}
