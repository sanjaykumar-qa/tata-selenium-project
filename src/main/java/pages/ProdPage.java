package pages;

import java.time.Duration;


import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.AbstractComponent.AbstractComponents;

public class ProdPage extends AbstractComponents {
	WebDriver driver;
	  WebDriverWait wait;
	public ProdPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		PageFactory.initElements( driver,this);
	}
	@FindBy(xpath="//a[normalize-space()='Add to cart']")
	WebElement mobile;
	@FindBy(xpath="//a[@id='cartur']")
	WebElement submit3;
	
	public CartPage addtocart() throws InterruptedException  {
		mobile.click();
		Alert SimpleAlert=wait.until(ExpectedConditions.alertIsPresent());
		System.out.print("simple Alert text:"+SimpleAlert.getText());
		Thread.sleep(1000);
		SimpleAlert.accept();
		
		submit3.click();
		CartPage headcart=new CartPage(driver);
		return headcart;
		
	}
}
