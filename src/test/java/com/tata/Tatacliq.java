package com.tata;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test
public class Tatacliq {
	WebDriver driver;
	public void landingpage() {
		driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().window().maximize();
driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();

}
}