package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabOpen1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver w = new ChromeDriver();
		w.manage().window().fullscreen();
		String str1 = w.getWindowHandle();
		w.get("https://www.google.com");
		Thread.sleep(1000);
		w.switchTo().newWindow(WindowType.TAB);
		String str2 = w.getWindowHandle();
		w.get("https://www.gmail.com");
		Thread.sleep(1000);
		w.switchTo().newWindow(WindowType.TAB);
		String str3 = w.getWindowHandle();
		w.get("https://www.facebook.com");
		Thread.sleep(1000);
		w.switchTo().window(str2);
		Thread.sleep(1000);
		w.switchTo().window(str1);
		Thread.sleep(1000);
		w.switchTo().window(str3);
		w.close();
		w.switchTo().window(str1);
	}
}
