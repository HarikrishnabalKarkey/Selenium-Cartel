package com.OMRBranch.Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day7_U0701 {
private void T0701_OMR() {
	WebDriver java= new ChromeDriver();
    java.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
    java.manage().window().maximize();
    WebElement stringsdrag = java.findElement(By.xpath("//li[@id='credit2']"));
    WebElement stringsdrop = java.findElement(By.id("java-class"));
    Actions act = new Actions(java);
    act.dragAndDrop(stringsdrag, stringsdrop).perform();
    WebElement listdrag = java.findElement(By.id("fourth"));
    WebElement listdrop = java.findElement(By.id("java-interface"));
    act.dragAndDrop(listdrag, listdrop).perform();
    WebElement actiondrag = java.findElement(By.id("fifth"));
    WebElement actiondrop = java.findElement(By.id("selenium-class"));
    act.dragAndDrop(actiondrag, actiondrop).perform();
    WebElement driverdrag = java.findElement(By.id("credit1"));
    WebElement driverdrop = java.findElement(By.xpath("//ol[@id='selenium-interface']"));
    act.dragAndDrop(driverdrag, driverdrop).perform();
    
    
    
    
    
    
    

}
	public static void main(String[] args) {
		Day7_U0701 java = new Day7_U0701();
		java.T0701_OMR();
	}

}
