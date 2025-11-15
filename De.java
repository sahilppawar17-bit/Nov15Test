package com.test;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class De {

	public static void main(String[] args) throws Exception {
		
		WebDriver fd = new ChromeDriver();
		
		fd.get("https://www.google.com/");
		System.out.println(fd.manage().window().getSize());
//		fd.manage().window().maximize();
//		System.out.println(fd.manage().window().getSize());
		Dimension d = new Dimension(500, 500);
		fd.manage().window().setSize(d);
		Thread.sleep(2000);
		fd.get("https://www.gmail.com/");
		fd.manage().window().maximize();
		fd.navigate().back();
		Thread.sleep(2000);
		fd.navigate().forward();
		
		fd.close();
	}
}
