package com.OMRBranch.Day14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day14_U1402 {
private void T1402_Selenium() {
	WebDriver driver  = new ChromeDriver();
	driver.get("https://www.omrbranch.com/javatraininginchennaiomr");
	List <WebElement> Count = driver.findElements(By.tagName("iframe"));
	int size = Count.size();
	System.out.println("Enter the Size of the List here: "+size);
	driver.switchTo().frame(1);
	WebElement Automation = driver.findElement(By.xpath("//h2[text()='Automation']"));
	System.out.println("Enter the Header here: "+Automation.getText());
	driver.switchTo().frame(1);
	WebElement Selenium = driver.findElement(By.xpath("//h4[text()='Selenium']"));
	System.out.println("Enter the Header here: "+Selenium.getText());
	driver.switchTo().frame(0);
    WebElement Actions = driver.findElement(By.xpath("//p[text()='Actions']"));
    System.out.println("Enter the Header here: "+Actions.getText());
    System.out.println("The concepts in Actions are: ");
	List<WebElement> Actions_Concepts = driver.findElements(By.tagName("li"));
	for (int i = 0; i <Actions_Concepts.size(); i++) {
		String text = Actions_Concepts.get(i).getText();
		
	}
	driver.switchTo().parentFrame();
	WebElement Selenium1 = driver.findElement(By.xpath("//h4[text()='Selenium']"));
	System.out.println("After switching I'm in: "+Selenium1.getText()+" Sub_header.");
	driver.switchTo().defaultContent();
	WebElement paragraph = driver.findElement(By.xpath("//div[@class='boxContent']"));
	String text = paragraph.getText();
	System.out.println("Enter the passage here: "+text);
	
	
}
	public static void main(String[] args) {
		Day14_U1402 action = new Day14_U1402();
		action.T1402_Selenium();

	}

}
