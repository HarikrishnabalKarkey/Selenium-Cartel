package com.OMRBranch.Day5;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver; 
public class Day5_U0503 {
private void T0503_Verification() {
	WebDriver verify = new ChromeDriver();
    verify.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
    WebElement gender = verify.findElement(By.xpath("//input[@id='male']"));
    gender.click();
    System.out.println("For Gender");
    boolean displayed = gender.isDisplayed();
    System.out.println("The value is Displayed."+displayed);
    boolean enabled = gender.isEnabled();
    System.out.println("The value is Enabled."+enabled);
    boolean selected = gender.isSelected();
    System.out.println("The value is Selected."+selected);
    System.out.println("=====================================");
    WebElement hobbies = verify.findElement(By.xpath("(//input[@class='form-check-input'])[1]"));
    hobbies.click();
    System.out.println("For Hobbies");
    boolean displayed1 = gender.isDisplayed();
    System.out.println("The value is Displayed."+displayed1);
    boolean enabled1 = gender.isEnabled();
    System.out.println("The value is Enabled."+enabled1);
    boolean selected1 = gender.isSelected();
    System.out.println("The value is Selected."+selected1);
    
}
	public static void main(String[] args) {
		Day5_U0503 radio = new Day5_U0503();
		radio.T0503_Verification();

	}

}
