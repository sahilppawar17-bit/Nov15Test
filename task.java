package com.test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class task {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver s = new ChromeDriver();
		WebDriver s1 = new FirefoxDriver();
		
		s.get("https://www.google.com/");
		Thread.sleep(2000);
		s1.get("https://www.gmail.com/");
		Thread.sleep(2000);
		s.manage().window().maximize();
		s1.manage().window().minimize();
		
		System.out.println(s.getTitle());
		System.out.println(s1.getCurrentUrl());
		
		System.out.println(s.getTitle().equalsIgnoreCase(s1.getTitle()));
		if(s.getTitle().compareTo(s1.getTitle())==s.getCurrentUrl().compareTo(s1.getCurrentUrl()))
		
		{
			System.out.println("TRUE");
		}
		else
		{
			System.out.println("FALSE");
		}
		Thread.sleep(8000);
		
		s.close();
		s1.close();
	}
}
