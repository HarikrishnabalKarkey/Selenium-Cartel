package com.OMRBranch.Day12;

import java.util.Iterator;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Day12_U1205 {
private void T1205_Testing() {
	WebDriver Greens = new ChromeDriver();
	Greens.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
    WebElement Skills = Greens.findElement(By.id("skills"));
    Select Skill = new Select(Skills);
    boolean multiple = Skill.isMultiple();
    System.out.println("The Dropdown is Multiple: "+multiple);
    if(multiple== true)
    {
    	System.out.println("The DropDown is Multiple you can proceed with your tasks.");
    }
    else {
    	System.out.println("The DropDown ain't multiple.");
    }    
}
private void T1213_allSkills() throws InterruptedException {
	WebDriver Greens = new ChromeDriver();
	Greens.manage().window().maximize();
	Greens.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
    WebElement Skills = Greens.findElement(By.id("skills"));
    Select Skill = new Select(Skills);
    Skill.selectByIndex(3);
    Skill.selectByValue("Data Analytics");
    Skill.selectByVisibleText("iPhone");
    Skill.selectByContainsVisibleText("Content");
    Skill.selectByIndex(2);
    Skill.selectByIndex(21);
    Skill.selectByIndex(4);
    Skill.selectByIndex(36);
    Skill.selectByIndex(56);
    List<WebElement> allSelectedOptions = Skill.getAllSelectedOptions();
    for (int i = 0; i < allSelectedOptions.size(); i++) {
	String domProperty = allSelectedOptions.get(i).getDomProperty("value");
	System.out.println("The skills are: "+domProperty);
	}
    Thread.sleep(6000);
    Skill.deselectAll();
    System.out.println("=======================================================================");
}
private void T1214_GETAllVALUES() {
	WebDriver Greens = new ChromeDriver();
	Greens.manage().window().maximize();
	Greens.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
    WebElement Skills = Greens.findElement(By.id("skills"));
    Select Skill = new Select(Skills);
    System.out.println("The Skills we Provide are: ");
    List<WebElement> All_options = Skill.getOptions();
    for (int index = 0; index <All_options.size(); index++) {
		String text = All_options.get(index).getText();
		System.out.println(text);
		
	}

}
	public static void main(String[] args) throws InterruptedException {
		Day12_U1205 Test =  new  Day12_U1205();
		Test.T1205_Testing();
		Test.T1213_allSkills();
		Test.T1214_GETAllVALUES();
		
	}

}
