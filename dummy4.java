package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dummy4 {
   public static void main(String[] args) throws InterruptedException {
	   
	   WebDriver sd = new ChromeDriver();
		sd.get("https://practicetestautomation.com/practice-test-login/");
		sd.manage().window().fullscreen();
		WebElement we =  sd.findElement(By.id("username"));
		we.click();
		we.sendKeys("vsdjid");
		Thread.sleep(2000);
		we.clear();
		we.sendKeys("student");
		    String s = we.getAttribute("value");
			System.out.println(we.getLocation());
			System.out.println(s);
			System.out.println(we.isDisplayed());
			System.out.println(we.isEnabled());
			System.out.println(we.isSelected());
			System.out.println(we.getSize());
			System.out.println(we.getTagName());
  }
}
