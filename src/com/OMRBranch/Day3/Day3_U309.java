package com.OMRBranch.Day3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_U309 {
private void T0309_Youtube() {
	WebDriver google  = new ChromeDriver();
	google.get("https://www.youtube.com/");

}
	public static void main(String[] args) {
		Day3_U309 youtube = new Day3_U309();
		youtube.T0309_Youtube();
	}

}
