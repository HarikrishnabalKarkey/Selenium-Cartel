package com.OMRBranch.Day6;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class Day6_U0601 {
private void T0601_Signup() throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.omrbranch.com/");
	WebElement signup = driver.findElement(By.xpath("(//a[@type ='text'])[2]"));
	signup.click();
	Thread.sleep(Duration.ofSeconds(6));
	WebElement firstname = driver.findElement(By.xpath("//input[@name='first_name']"));
	firstname.sendKeys("Harikrishnabal");
	WebElement lastname = driver.findElement(By.xpath("//input[@name='last_name']"));
    lastname.sendKeys("Karkey");
    WebElement day = driver.findElement(By.xpath("//select[@name='day']"));
    day.sendKeys("2");
    WebElement month = driver.findElement(By.xpath("//select[@name='month']"));
    month.sendKeys("February");
    WebElement year = driver.findElement(By.xpath("//select[@name='year']"));
    year.sendKeys("2004");
    WebElement gender = driver.findElement(By.xpath("(//input[@name='gender'])[1]"));
    gender.click();
    WebElement hobbies = driver.findElement(By.xpath("(//input[@name='hobbies[]'])[4]"));
    hobbies.click();
    WebElement email = driver.findElement(By.xpath("//input[@id='signupEmail']"));
    email.sendKeys("harikrishnabaldgl@gmail.com");
    WebElement contact = driver.findElement(By.xpath("//input[@id='signupMobile']"));
    contact.sendKeys("9345817026");
    WebElement password = driver.findElement(By.xpath("//input[@name='signup_password']"));
    password.sendKeys("H@ri20204");
    WebElement confirmPassword = driver.findElement(By.xpath("//input[@name='confirm_password']"));
    confirmPassword.sendKeys("H@ri20204");
    WebElement signupButton = driver.findElement(By.xpath("//button[@id='sub_button']"));
    signupButton.click();
    }

public static void main(String[] args) throws InterruptedException {
	Day6_U0601 signing_up = new Day6_U0601();
	signing_up.T0601_Signup();

	WebDriver drive = new ChromeDriver();
	drive.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
	drive.manage().window().maximize();
	WebElement pastDate = drive.findElement(By.xpath("//button[text()='Right click to enter past date']"));
	Actions act = new Actions(drive);
	act.contextClick().perform();


}
}
