package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class point {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver we = new ChromeDriver();
		we.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
		we.manage().window().fullscreen();
		WebElement wd = we.findElement(By.id("name"));
		wd.click();
		wd.sendKeys("Sahil");
		Thread.sleep(2000);
		wd = we.findElement(By.id("email"));
		wd.click();
		wd.sendKeys("sahil@gmail.com");
		Thread.sleep(2000);
	//	wd = we.findElement(By.id("gender"));
	//	wd.click();
	//	Thread.sleep(1000);
		wd = we.findElement(By.xpath("//input[@id='name']//following::input[2]"));
		wd.click();
	//	wd = we.findElement(By.xpath("//input[@id='name']//following::input[4]"));
	//	wd.click();
		Thread.sleep(1000);
		wd = we.findElement(By.id("mobile"));
		wd.click();
		wd.sendKeys("6864128433");
		Thread.sleep(1000);
		wd = we.findElement(By.id("dob"));
		wd.click();
		wd.sendKeys("03-08-2003");
		Thread.sleep(1000);
		wd = we.findElement(By.id("subjects"));
		wd.click();
		wd.sendKeys("Maths");
		Thread.sleep(1000);
		wd = we.findElement(By.xpath("//input[@id='name']//following::input[8]"));
		wd.click();
		Thread.sleep(1000);
		we.findElement(By.name("picture")).sendKeys("C:\\Users\\CDAC\\Pictures");
		Thread.sleep(1000);
		wd = we.findElement(By.xpath("//textarea[@id=\"picture\"]"));
		wd.click();
		wd.sendKeys("MET CDAC NASHIK ");
		Thread.sleep(1000);
		WebElement state = we.findElement(By.xpath("//select[@id='state']"));
		Select sr = new Select(state);
		sr.selectByIndex(3);
		System.out.println(state.getText());
		Thread.sleep(1000);
		WebElement city = we.findElement(By.xpath("//select[@id='city']"));
		Select s = new Select(city);
		s.selectByIndex(2);
		Thread.sleep(1000);
		wd = we.findElement(By.xpath("//input[@id='name']//following::input[12]"));
		wd.click();
		Thread.sleep(1000);
		wd = we.findElement(By.xpath("//a[@href='login.php']"));
		wd.click();
		we.manage().window().fullscreen();
	}
}
