package com.Eg;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello World");
		WebDriver d =new ChromeDriver();
		d.get("https://www.amazon.in/");
	
		WebElement searchBox=d.findElement(By.id("twotabsearchtextbox"));
		//searchBox.sendKeys("T-SHIRTS");
//		System.out.println("Before");
		//WebElement s=d.findElement(By.id("sac-suggestion-row-1-cell-1"));
		//System.out.println("hjdsh ubd"+s.getText());
		//s.click();
		//*[@id="twotabsearchtextbox"]
		
		
		WebElement s=d.findElement(By.id("twotabsearchtextbox"));
		boolean b=s.isEnabled();
		System.out.println(b);
		s.click();
		boolean bl=s.isEnabled();
		System.out.println(bl);
		
		
	}

}
