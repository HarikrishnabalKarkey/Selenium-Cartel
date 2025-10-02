package com.OMRBranch.Day1;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day1_U0101 {
private void T0101_OMRBranch(){
	WebDriver chrome = new ChromeDriver();//Upcasting
	//to Launch the URL
	chrome.get("https://www.omrbranch.com/");
	//to get the title
	String title = chrome.getTitle();
	System.out.println("The Title of WebPage is "+title);
	//to get the URL
	String URL = chrome.getCurrentUrl();
	System.out.println("The URL of WebPage is "+URL);
	//to terminate the browser
	chrome.quit();
	}
private void T0102_TrainingOMR() {
	WebDriver Drive = new ChromeDriver();
	Drive.get("https://www.traininginomr.co.in/");
	String title = Drive.getTitle();
	System.out.println("The Title of WebPage is "+title);
	String currentUrl = Drive.getCurrentUrl();
	System.out.println("The URL of WebPage is "+currentUrl);
	Drive.quit();
}
private void T0103_greenstech() {
	WebDriver google = new ChromeDriver();
	google.get("https://greenstech.in");
	String title = google.getTitle();
	System.out.println("The Title of WebPage is "+title);
	String currentUrl = google.getCurrentUrl();
	System.out.println("The URL of WebPage is "+currentUrl);
	google.quit();	
}
public static void main(String[] args) {
	Day1_U0101 Day_01 = new Day1_U0101();
	Day_01.T0101_OMRBranch();
	Day_01.T0102_TrainingOMR();
	Day_01.T0103_greenstech();
}
}
