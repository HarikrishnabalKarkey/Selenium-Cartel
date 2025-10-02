package com.OMRBranch.Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4_U0407 {
private void T0407_Contact() {
	WebDriver content= new ChromeDriver();
    content.get("https://traininginomr.co.in/contact/#");
    WebElement element = content.findElement(By.xpath("//span[text()='19, Balamurugan Garden, Rajiv Gandhi Salai, Thoraipakkam, Chennai 600097']"));
    String text = element.getText();
    System.out.println("Enter the address: "+text);
    WebElement element2 = content.findElement(By.xpath("//span[text()='contact@traininginomr.co.in']"));
    String text2 = element2.getText();
    System.out.println("Enter the email address: "+text2);
    WebElement element3 = content.findElement(By.xpath("//span[text()='+91 89399 82288']"));
    String text3 = element3.getText();
    System.out.println("Enter the Phone number: "+text3);
}
	public static void main(String[] args) {
		Day4_U0407 contact = new Day4_U0407();
		contact.T0407_Contact();
	}

}
