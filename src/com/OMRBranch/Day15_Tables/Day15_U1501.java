package com.OMRBranch.Day15_Tables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day15_U1501 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://ninjatables.com/examples-of-data-table-design-on-website/?srsltid=AfmBOoo8oG87H0SpdNTrIbUnZGnH2nL2bfY7mw1E58TQcoCK2IafMQr5");
		WebElement Table = driver.findElement(By.id("footable_17874"));
		List<WebElement> TableRow = Table.findElements(By.tagName("tr"));
		WebElement lastrow = TableRow.get(TableRow.size()-1);
		//for (int i = 0; i < TableRow.size(); i++) {
		//WebElement rows = TableRow.get(i);
			List<WebElement> datas = lastrow.findElements(By.tagName("td"));
			/* for (int j = 0; j < datas.size(); j++) {
			WebElement tabledatas = datas.get(j);
			String text = tabledatas.getText();
			if (text.equals("Hannigan")) {
				System.out.println("Row Index is: "+i);
				System.out.println("Column Index is: "+j);
				System.out.println("Text is: "+text);
			}*/
			for (int i = 0; i < datas.size(); i++) {
				WebElement value = datas.get(i);
				String text = value.getText();
				System.out.println("The Last row values are: "+text);
			}
			
				
			}
			
		
		

	}


