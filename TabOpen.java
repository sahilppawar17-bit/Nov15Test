package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabOpen {
	public static void main(String[] args) throws Exception {
		
		WebDriver w = new ChromeDriver();
		w.manage().window().fullscreen();
		String pw = w.getWindowHandle();
		w.get("https://www.google.com");
		Thread.sleep(1000);
		w.switchTo().newWindow(WindowType.TAB);
		String cw = w.getWindowHandle();
		w.get("https://www.gmail.com");
		w.switchTo().window(pw);
	}
}
