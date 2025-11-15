package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragdrop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver w = new ChromeDriver();
		w.get("https://demo.guru99.com/test/drag_drop.html");
		w.manage().window().fullscreen();
		WebElement w1 = w.findElement(By.id("fourth"));
		WebElement w2 = w.findElement(By.id("amt7"));
		Actions a = new Actions(w);
		a.dragAndDrop(w1, w2).build().perform();
		Thread.sleep(1000);
		WebElement w3 = w.findElement(By.id("credit2"));
		WebElement w4 = w.findElement(By.id("bank"));
		Actions a1 = new Actions(w);
		Thread.sleep(1000);
		a1.dragAndDrop(w3, w4).build().perform();
		Thread.sleep(1000);
	}
}
