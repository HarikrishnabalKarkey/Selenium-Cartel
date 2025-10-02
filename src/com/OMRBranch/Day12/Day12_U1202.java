package com.OMRBranch.Day12;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Day12_U1202 {
private void T1202_OddNumber() throws InterruptedException {
	WebDriver Greens = new ChromeDriver();
	Greens.get("https://www.omrbranch.com/");
	Greens.manage().window().maximize();
    WebElement Signup = Greens.findElement(By.xpath("(//a[@type='text'])[2]"));
	Signup.click();
	Thread.sleep(Duration.ofSeconds(7));
	WebElement Month = Greens.findElement(By.name("month"));
	Select value2 = new Select(Month);
	List<WebElement> allmonths = value2.getOptions();
	int[] oddIndices = {1,3,5,7,9,11};
	System.out.println(" === Odd Index Months === ");
	for (int i : oddIndices) {
		if (i< allmonths.size()) {
			WebElement months = allmonths.get(i);
			String Monthtext = months.getText().trim();	
			System.out.println("Index"+ i +"--->"+Monthtext);
			 value2.selectByIndex(i);
			 Thread.sleep(Duration.ofSeconds(2));
			 String Selectingtext = value2.getFirstSelectedOption().getText().trim();
			if (Selectingtext.equals(Monthtext)) {
				 System.out.println("'" + Monthtext + "' is selectable.");
			} else if(Selectingtext != Monthtext) {
				 System.out.println("Failed to select '" + Monthtext + "They are in even index.");
			}else {
                System.out.println("Index " + i + " is out of range.");
            }		
		}	
	}
	System.out.println("-------------------------------------------------------------------------------");
}
private void T1203_EvenNumber() throws InterruptedException {
	WebDriver Greens = new ChromeDriver();
	Greens.get("https://www.omrbranch.com/");
	Greens.manage().window().maximize();
    WebElement Signup = Greens.findElement(By.xpath("(//a[@type='text'])[2]"));
	Signup.click();
	Thread.sleep(Duration.ofSeconds(7));
	WebElement Months = Greens.findElement(By.name("month"));
	Select EvenMonth = new Select(Months);
	List<WebElement> allmonth = EvenMonth.getOptions();
	int[] eveIndices = {2,4,6,8,10,12};
	System.out.println(" === Even Index Months === ");
	for (int evenIndex : eveIndices) {
		if(evenIndex < allmonth.size()) {
			WebElement even = allmonth.get(evenIndex);
			String monthText = even.getText().trim();
			System.out.println("Index "+evenIndex+ "--> "+monthText);
			EvenMonth.selectByIndex(evenIndex);
			Thread.sleep(Duration.ofSeconds(2));
			String EvenMonth_text = EvenMonth.getFirstSelectedOption().getText().trim();
			if (EvenMonth_text.equals(monthText)) {
				 System.out.println("'" + monthText + "' is selectable.");
			}  else if(EvenMonth_text != monthText) {
				 System.out.println("Failed to select '" + monthText + "They are in even index.");
			}
			else {
				System.out.println("Index " + evenIndex + " is out of range.");
			}	
		}
	}
	System.out.println("-------------------------------------------------------------------------------");
}
private void T1204_PrimeNumber() throws InterruptedException {
	
	WebDriver Greens = new ChromeDriver();
	Greens.get("https://www.omrbranch.com/");
	Greens.manage().window().maximize();
    WebElement Signup = Greens.findElement(By.xpath("(//a[@type='text'])[2]"));
	Signup.click();
	Thread.sleep(Duration.ofSeconds(7));
	WebElement Months = Greens.findElement(By.name("month"));
	Select PrimeMonth = new Select(Months);
	List<WebElement> allmonth = PrimeMonth.getOptions();
	System.out.println(" === Prime Index Months === ");
	int[] PrimeIndices = {2,3,5,7,11};
	for (int PrimeIndex :PrimeIndices) {
		if(PrimeIndex < allmonth.size()) {
			WebElement even = allmonth.get(PrimeIndex);
			String monthText = even.getText().trim();
			System.out.println("Index "+PrimeIndex+ "--> "+monthText);
			PrimeMonth.selectByIndex(PrimeIndex);
			Thread.sleep(Duration.ofSeconds(2));
			String PrimeMonth_text = PrimeMonth.getFirstSelectedOption().getText().trim();
			if (PrimeMonth_text.equals(monthText)) {
				 System.out.println("'" + monthText + "' is selectable.");
			}  else if(PrimeMonth_text != monthText) {
				 System.out.println("Failed to select '" + monthText + "They are in even index.");
			}
			else {
				System.out.println("Index " + PrimeIndex + " is out of range.");
			}	
		}	
	}
	System.out.println("-------------------------------------------------------------------------------");
}

	public static void main(String[] args) throws InterruptedException {
		Day12_U1202 omr = new Day12_U1202();
		omr.T1202_OddNumber();
        omr.T1203_EvenNumber();
        omr.T1204_PrimeNumber();
	}

}
