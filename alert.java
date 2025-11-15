package com.test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class alert {
	public static void main(String[] args) throws Exception {
		
		WebDriver w = new ChromeDriver();
		w.get("https://demo.automationtesting.in/Alerts.html");
		w.manage().window().fullscreen();
		WebElement we = w.findElement(By.xpath("//button[@onclick='alertbox()']"));
		Thread.sleep(1000);
		we.click();
		Thread.sleep(1000);
		Alert al = w.switchTo().alert();
		System.out.println(al.getText());
		Thread.sleep(1000);
		al.accept();
		Thread.sleep(1000);
		we = w.findElement(By.xpath("//a[@href='#CancelTab']"));
		we.click();
		we = w.findElement(By.xpath("//button[@onclick='confirmbox()']"));
		Thread.sleep(1000);
		we.click();
		Thread.sleep(1000);
		Alert ale = w.switchTo().alert();
		System.out.println(ale.getText());
		Thread.sleep(1000);
		ale.dismiss();
		we = w.findElement(By.id("demo"));
		System.out.println(we.getText());
	}
}
