package com.OMRBranch.Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day2_U0203 {
private void T0203_TrainingOMR() {
	WebDriver greenstech = new ChromeDriver();
	greenstech.get("https://www.omrbranch.com/apitestingtraininginchennaiomr/");
	WebElement firstname = greenstech.findElement(By.id("first_name"));
    firstname.sendKeys("GreensTech");
    WebElement lastname = greenstech.findElement(By.id("last_name"));
    lastname.sendKeys("OMR");
    WebElement address = greenstech.findElement(By.xpath("//textarea[@class='form-control address']"));
    address.sendKeys("Plot No 19, Plot No 19, Opposite Geetham Hotel, Balamurugan Garden, Rajiv Gandhi Salai,OMR,Thoraipakkam-600097(Opposite Geetham Hotel, Balamurugan Garden)");
    WebElement phoneno = greenstech.findElement(By.id("phone"));
    phoneno.sendKeys("9345817026");
    WebElement email = greenstech.findElement(By.id("email"));
	email.sendKeys("greenstechchennaiomr@gmail.com");
    WebElement password = greenstech.findElement(By.id("password"));
    password.sendKeys("Greens@123");
    WebElement confirm_password = greenstech.findElement(By.id("confirm-password"));
    confirm_password.sendKeys("Greens@123");
    
} 

	public static void main(String[] args) {
		Day2_U0203 OMR = new Day2_U0203();
		OMR.T0203_TrainingOMR();

	}

}
