package com.OMRBranch.Day14;
import java.util.Iterator;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Day14_U1401 {
private void T1401_NestedFrames() {
		WebDriver driver  = new ChromeDriver();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");
		List <WebElement> Count = driver.findElements(By.tagName("iframe"));
		int size = Count.size();
		System.out.println("Enter the Size of the List here: "+size);
		driver.switchTo().frame(1);
		WebElement Automation = driver.findElement(By.xpath("//h2[text()='Automation']"));
		System.out.println("Enter the Header here: "+Automation.getText());
		driver.switchTo().frame(0);
		WebElement Core_Java = driver.findElement(By.xpath("//h4[text()='Core Java']"));
        System.out.println("Enter the header here: "+Core_Java.getText());
        driver.switchTo().frame(0);
		WebElement OOPS = driver.findElement(By.xpath("//p[text()='1.1 OOPS']"));
		System.out.println("Enter the Sub-Header here: "+OOPS.getText());
		System.out.println("The concepts in OOPS are: ");
        List<WebElement> OOPs_Concepts = driver.findElements(By.tagName("li"));
        for (int i = 0; i < OOPs_Concepts.size(); i++) {
			String text = OOPs_Concepts.get(i).getText();
			System.out.println(text);
		}
        driver.switchTo().parentFrame();
        WebElement Core_Java1 = driver.findElement(By.xpath("//h4[text()='Core Java']"));
        System.out.println("After switching I'm at  "+Core_Java1.getText()+" sub_header.");
        driver.switchTo().frame(1);
        WebElement Collections = driver.findElement(By.xpath("//p[text()='1.2 Collections']"));
        System.out.println("Enter the Sub-Header here: "+Collections.getText());
        System.out.println("The concepts in Collections are: ");
        List<WebElement> Collections_Concepts = driver.findElements(By.tagName("li"));
        for (int i = 0; i < Collections_Concepts.size() ; i++) {
			String text = Collections_Concepts.get(i).getText();
			System.out.println(text);
		}
        driver.switchTo().parentFrame();
        driver.switchTo().frame(1);
        WebElement Collections1 = driver.findElement(By.xpath("//p[text()='1.2 Collections']"));
        System.out.println("After switching I'm at  "+Collections1.getText()+" Sub_header.");
        driver.switchTo().parentFrame();
        WebElement Core_Java2 = driver.findElement(By.xpath("//h4[text()='Core Java']"));
        System.out.println("After switching again I'm at "+Core_Java2.getText()+" Sub_header.");
        driver.switchTo().parentFrame();
        WebElement Automation1 = driver.findElement(By.xpath("//h2[text()='Automation']"));
		System.out.println("After all the switching now I'm finally at "+Automation1.getText()+" Header.");      
}
	public static void main(String[] args) {
		Day14_U1401 nest = new Day14_U1401();
		nest.T1401_NestedFrames();

	}
}
