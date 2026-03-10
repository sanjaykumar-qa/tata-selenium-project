package com.AbstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.CartPage;



public class AbstractComponents {
	WebDriver driver;
	public AbstractComponents(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements( driver,this);
}
	@FindBy(xpath="//span[normalize-space()='Shopping cart']")
	WebElement cartHeader;

	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
	}
	public CartPage gotoCartPage() {
		cartHeader.click();
		CartPage cartpag=new CartPage(driver);
		return cartpag;
}
	public  void waitForElementtoDisappear(WebElement ele) throws InterruptedException {
		Thread.sleep(1000);
}
}
