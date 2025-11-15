package com.test;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class screenshots {

	public static void main(String[] args) throws Exception  {
		
		WebDriver w = new ChromeDriver();
		w.get("https://demo.guru99.com/test/drag_drop.html");
		
		File screenshot = ((TakesScreenshot)w).getScreenshotAs(OutputType.FILE);
		Files.copy(screenshot,new File("C:\\Users\\CDAC\\Sahil\\SDM\\src.png"));
	}
}
