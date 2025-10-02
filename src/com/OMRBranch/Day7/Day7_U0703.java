package com.OMRBranch.Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Day7_U0703 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver prime= new ChromeDriver();
		prime.get("https://www.amazon.in/");
		WebElement prime_member = prime.findElement(By.xpath("//span[text()='Prime']"));
	    Actions act = new Actions(prime);
	    act.moveToElement(prime_member).perform();
	    Thread.sleep(3000);
	    WebElement join_prime = prime.findElement(By.xpath("//a[text()='Join Prime Now']"));
	    join_prime.click();
	    WebElement text = prime.findElement(By.xpath("//span[text()='One membership, many benefits']"));
	    String text2 = text.getText();
	    System.out.println("Print the text here: "+text2);
	
	
	}

	

}
