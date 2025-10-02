package com.OMRBranch.Day5;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day5_U0505 {
private void T0505_Checkbox() {
	WebDriver OMR = new ChromeDriver();
    OMR.get("https://www.omrbranch.com/");
    WebElement checkbox = OMR.findElement(By.xpath("//input[@type='checkbox']"));
    //checkbox.click();
	String domProperty = checkbox.getDomProperty("value");
	System.out.println("Enter the Status of a check box(On/off): "+domProperty);
	boolean Selected = checkbox.isSelected();
	if (Selected== true) {
		System.out.println("The check box is selected.");
	} else {
		System.out.println("The check box isn't selected.");
	}
    
    
}
	public static void main(String[] args) {
		Day5_U0505 checkbox = new Day5_U0505();
		checkbox.T0505_Checkbox();

	}

}
