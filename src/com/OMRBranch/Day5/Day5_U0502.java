package com.OMRBranch.Day5;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day5_U0502 {
private void T0502_Credentials() {
	WebDriver info = new ChromeDriver();
    info.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
    WebElement firstname = info.findElement(By.xpath("//input[@id='first_name']"));
    firstname.sendKeys("harikrishnabal");
	String domProperty_firstname = firstname.getDomProperty("value");
	System.out.println("Enter the First_Name "+domProperty_firstname);
	WebElement lastname = info.findElement(By.xpath("//input[@id='last_name']"));
	lastname.sendKeys("karkey");
	String domProperty_lastname = lastname.getDomProperty("value");
	System.out.println("Enter the Last_Name "+domProperty_lastname);
	WebElement address = info.findElement(By.xpath("//textarea[@cols='50']"));
	address.sendKeys("ICICI Bank Upstairs, Balamurugan Garden,Plot No 19, Opposite Sangeetha Hotel, Rajiv Gandhi Salai,OMR,Thoraipakkam-600097");
	String domProperty_Address = address.getDomProperty("value");
	System.out.println("Enter the Address "+domProperty_Address);
	WebElement password = info.findElement(By.xpath("//input[@id='password']"));
    password.sendKeys("H@ri0202");
	String domProperty_password = password.getDomProperty("value");
	System.out.println("Enter the password "+domProperty_password);
	boolean displayed = password.isDisplayed();
	System.out.println("The Password is displayed "+displayed);
	if (displayed == true) {
		WebElement confirm_password = info.findElement(By.xpath("//input[@id='confirm-password']"));
		confirm_password.sendKeys("Hari0202");
		String domProperty_Confirm_password = confirm_password.getDomProperty("value");
		System.out.println("Enter the Password again to confirm: "+domProperty_Confirm_password);
		System.out.println("Your Password is confirmed. Proceed with the next step.");
	}
	else {
		System.out.println("The Password doesn't match.");

	}
	}


	public static void main(String[] args) {
		Day5_U0502 user = new Day5_U0502();
		user.T0502_Credentials();

	}

}
