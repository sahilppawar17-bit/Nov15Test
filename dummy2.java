package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dummy2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver sd = new ChromeDriver();
		sd.get("https://practicetestautomation.com/practice-test-login/");
		sd.manage().window().fullscreen();
		WebElement we =  sd.findElement(By.id("username"));
		we.click();
		we.sendKeys("husharshraddha");
		Thread.sleep(2000);
		we.clear();
		we.sendKeys("student");
		WebElement we1 = sd.findElement(By.id("password"));
		we1.click();
		we1.sendKeys("husharshraddha");
		Thread.sleep(2000);
		we1.clear();
		we1.sendKeys("Password123");
		WebElement we2 = sd.findElement(By.id("submit"));
		we2.click();
	}
}
