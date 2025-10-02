package com.OMRBranch.Day5;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day5_U0501 {
private void T0501_Print() {
	WebDriver OMR = new ChromeDriver();
    OMR.get("https://www.omrbranch.com/");
    WebElement username = OMR.findElement(By.xpath("(//input[@type='email'])[1]"));
    username.sendKeys("harikrishnabaldgl@gmail.com");
	String domProperty = username.getDomProperty("value");
	System.out.println("The Username entered is: "+domProperty);
    WebElement password = OMR.findElement(By.xpath("//input[@id='pass']"));
    password.sendKeys("H@ri0202");
	String domProperty2 = password.getDomProperty("value");
    System.out.println("The Password entered is: "+domProperty2);
}
	public static void main(String[] args) {
		Day5_U0501 login = new Day5_U0501();
		login.T0501_Print();

	}

}
