package com.OMRBranch.Day13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day13_U1301 {
private void T1301_WithinFrames() {
	WebDriver drive = new ChromeDriver();
	drive.get("https://www.omrbranch.com/javatraininginchennaiomr");
    //drive.switchTo().frame(drive.findElement(By.xpath("//iframe[@id='java-content']")));
	drive.switchTo().frame(0);
    WebElement text = drive.findElement(By.xpath("//h4[text()='Have Fun While You Learn']"));
    System.out.println("Enter the Text inside the Frame: "+text.getText());
    WebElement inside_Text = drive.findElement(By.xpath("//p[contains(text(),'Take the pleasure')]"));
    String text2 = inside_Text.getText();
    System.out.println("Enter the Passage inside the Frame: "+text2);
    drive.switchTo().defaultContent();
    WebElement Paragraph = drive.findElement(By.xpath("//div[@class='boxContent']"));
    String text3 = Paragraph.getText();
    System.out.println("Enter the Paragraph Outside of the Frame: "+text3);
    drive.quit();





}
	public static void main(String[] args) {
		Day13_U1301 frame = new Day13_U1301();
		frame.T1301_WithinFrames();

	}

}
