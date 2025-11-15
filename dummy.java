package com.test;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dummy {

	public static void main(String[] args) throws InterruptedException{
		
		WebDriver sd = new ChromeDriver();
		sd.get("https://practicetestautomation.com/practice-test-login/");
		sd.manage().window().fullscreen();
		sd.findElement(By.id("username")).sendKeys("demo");
		Thread.sleep(2000);
		sd.findElement(By.id("username")).clear();
		Thread.sleep(2000);
		sd.findElement(By.id("username")).sendKeys("student");
		sd.findElement(By.id("password")).sendKeys("Password123");
		sd.findElement(By.id("submit")).click();
		sd.manage().window().fullscreen();
	}
}
