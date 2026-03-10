package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.AbstractComponent.AbstractComponents;



public class CartPage extends AbstractComponents {
	WebDriver driver;
	public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
}
	@FindBy(xpath="//button[normalize-space()='Place Order']")
	WebElement placeorder;
	@FindBy(id="name")
	WebElement Name;
	@FindBy(id="country")
	WebElement Country;
	@FindBy(id="city")
	WebElement City;
	@FindBy(id="card")
	WebElement Card;
	@FindBy(id="month")
	WebElement Month;
	@FindBy(id="year")
	WebElement Year;
	@FindBy(xpath="//button[normalize-space()='Purchase']")
	WebElement purchase;
	@FindBy(xpath="//h2[normalize-space()='Thank you for your purchase!']")
	WebElement conformationMessage;
	@FindBy(xpath="//button[normalize-space()='OK']")
	WebElement Ok ;
	
	public void gotoCheck() {
		placeorder.click();
		Name.sendKeys("sanjay");
		Country.sendKeys("India");
		City.sendKeys("Coimbatore");
		Card.sendKeys("852349449413");
		Month.sendKeys("3");
		Year.sendKeys("2026");
		purchase.click();
		
	}	
		public String getConformationMessage() {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(conformationMessage));
	        String text = conformationMessage.getText();
	        Ok.click();
			return text;
		
}
}