package com.OMRBranch.Day11;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day11_U1104 {
	String user = "User does not exist";
private void T1104_OMR() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.omrbranch.com/");
	JavascriptExecutor script = (JavascriptExecutor) driver;
	WebElement email = driver.findElement(By.id("email"));
	script.executeScript("arguments[0].setAttribute('value','harikrishnabaldgl@gmail.com')",email);
	WebElement password = driver.findElement(By.id("pass"));
	WebElement loginBTN = driver.findElement(By.xpath("//button[text()='Login']"));
	script.executeScript("arguments[0].setAttribute('value','Greens@123')",password);
	script.executeScript("arguments[0].click()",loginBTN);
	Object executeScript = script.executeScript("return arguments[0].getAttribute('value')",email);
	String username =(String)executeScript;
	System.out.println("Enter the Username: "+username);
	Object executeScript2 = script.executeScript("return arguments[0].getAttribute('value')",password);
	String passkey = (String)executeScript2;
	System.out.println("Enter the password: "+passkey);
	WebElement text = driver.findElement(By.xpath("//b[text()='User does not exist']"));
	String text2 = text.getText();	
  if (user.equals(text2)) {
	System.out.println(text2+" Please check the id you have entered.");
	} 
  else {
     System.out.println("User exists you can proceed");
	}
}
	public static void main(String[] args) {
    Day11_U1104	user = new Day11_U1104();
    user.T1104_OMR();

	}

}
