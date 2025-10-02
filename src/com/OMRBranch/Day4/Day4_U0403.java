package com.OMRBranch.Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4_U0403 {
private void T0403_JavaTraining() {
	WebDriver java= new ChromeDriver();
    java.get("https://www.omrbranch.com/javatraininginchennaiomr");
    WebElement text = java.findElement(By.xpath("//p[text()='We undertake ']"));
    text.getText();
}
	public static void main(String[] args) {
   Day4_U0403 java = new Day4_U0403();
   java.T0403_JavaTraining();  

	}

}
