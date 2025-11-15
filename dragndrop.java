package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragndrop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver w = new ChromeDriver();

		w.get("https://demo.automationtesting.in/Static.html");
		w.manage().window().fullscreen();
		
		WebElement we = w.findElement(By.id("angular"));
		WebElement we1 = w.findElement(By.id("mongo"));
		WebElement we2 = w.findElement(By.id("node"));
		WebElement wd = w.findElement(By.id("droparea"));
		Actions a = new Actions(w);
		a.dragAndDrop(we, wd).build().perform(); 
		Thread.sleep(1000);
		Actions a1 = new Actions(w);
		a1.dragAndDrop(we1, wd).build().perform();
		Thread.sleep(1000);
		Actions a2 = new Actions(w);
		a2.dragAndDrop(we2, wd).build().perform();
		Thread.sleep(1000);
		
	}
}
