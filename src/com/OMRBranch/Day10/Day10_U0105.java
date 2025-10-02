package com.OMRBranch.Day10;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day10_U0105 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver movie = new ChromeDriver();
		movie.get("https://in.bookmyshow.com/");
		movie.manage().window().maximize();
		Thread.sleep(3000);
		WebElement location = movie.findElement(By.xpath("//input[@type='text']"));
		location.sendKeys("coimbatore");
		Thread.sleep(3000);
		WebElement location_configure = movie.findElement(By.xpath("//strong[text()='Coimbatore']"));
		location_configure.click();
		Thread.sleep(3000);
		WebElement book_show = movie.findElement(By.xpath("//div[text()='Jurassic World: Rebirth']"));
		book_show.click();
		Thread.sleep(3000);
		WebElement Book_tickets = movie.findElement(By.xpath("(//span[text()='Book tickets'])[1]"));
        Book_tickets.click();
        Thread.sleep(3000);
        WebElement language = movie.findElement(By.xpath("(//span[text()='3D'])[1]"));
        language.click();
        Thread.sleep(3000);
        WebElement show_timing = movie.findElement(By.xpath("(//div[text()='4K DOLBY ATMOS'])[1]"));
        show_timing.click();
        Thread.sleep(3000);
        WebElement seats = movie.findElement(By.xpath("//div[@id='proceed-Qty']"));
        seats.click();
        Thread.sleep(3000);
        WebElement finalstep = movie.findElement(By.xpath("//div[@class='seats']"));
        File temporary = finalstep.getScreenshotAs(OutputType.FILE);
        System.out.println("Enter the Temporary location: "+temporary);
        File Destination = new File(System.getProperty("user.dir")+"\\Screenshot_Library\\\\BookMyShow.png");
        FileUtils.copyFile(temporary, Destination);
        System.out.println("Enter the Eclipse location: "+Destination);
        
        
	}

}
