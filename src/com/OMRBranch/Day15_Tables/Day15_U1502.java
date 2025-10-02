package com.OMRBranch.Day15_Tables;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day15_U1502{
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://ninjatables.com/examples-of-data-table-design-on-website/?srsltid=AfmBOoo8oG87H0SpdNTrIbUnZGnH2nL2bfY7mw1E58TQcoCK2IafMQr5");
	WebElement Table = driver.findElement(By.id("ntb_table"));
	List<WebElement> T_Row = Table.findElements(By.tagName("tr"));
	for (int i = 0; i < T_Row.size(); i++) {
		 WebElement rows = T_Row.get(i);
		 List<WebElement> Heading = rows.findElements(By.tagName("th"));
		 for (int j = 0; j < Heading.size(); j++) {
			WebElement heads = Heading.get(j);
			System.out.println("The Headings in the table are: "+heads.getText());
		 }
		}
		
}
}
