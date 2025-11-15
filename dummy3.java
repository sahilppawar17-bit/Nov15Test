package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dummy3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver sd = new ChromeDriver();
		sd.get("https://practicetestautomation.com/practice-test-login/");
		sd.manage().window().fullscreen();
		WebElement we =  sd.findElement(By.id("username"));
		we.click();
		we.sendKeys("husharshraddha");
		Thread.sleep(2000);
		WebElement we1 =  sd.findElement(By.id("submit"));
		we1.click();
		we =  sd.findElement(By.id("error"));
		Thread.sleep(2000);
		System.out.println(we.getText());
		we =  sd.findElement(By.id("username"));
		we.click();
		we.sendKeys("student");
		Thread.sleep(2000);
		we =  sd.findElement(By.id("password"));
		we.click();
		we.sendKeys("husharshraddha");
		Thread.sleep(2000);
		we =  sd.findElement(By.id("submit"));
		we.click();
//		System.out.println(we1.getTagName());
		we =  sd.findElement(By.id("error"));
		Thread.sleep(2000);
		System.out.println(we.getText());
		
	}
}
