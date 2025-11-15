package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

	public static void main(String[] args) {
		
		WebDriver w = new ChromeDriver();
		w.manage().window().fullscreen();
		w.get("https://accounts.saucelabs.com/am/XUI/#login/");
		WebElement textbox = w.findElement(By.id("idToken1"));
		textbox.click();
		
		Actions a = new Actions(w);
		a.moveToElement(textbox).contextClick().build().perform();
		textbox.sendKeys("Sahil");
		a.doubleClick(textbox).build().perform();
	}
}
