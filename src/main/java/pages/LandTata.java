package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.AbstractComponent.AbstractComponents;

public class LandTata extends AbstractComponents {
	WebDriver driver; 
	public LandTata(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements( driver,this);
}
	@FindBy(xpath="//a[@id='login2']")
	WebElement submit1;
	@FindBy(id="loginusername")
	WebElement userName;
	@FindBy(id="loginpassword")
	WebElement password;
	@FindBy(xpath="//button[normalize-space()='Log in']")
	WebElement submit;
	@FindBy(xpath="//a[normalize-space()='Nexus 6']")
	WebElement Touch;
	
	public ProdPage Login() throws InterruptedException {
		Thread.sleep(2000);
		submit1.click();
		userName.sendKeys("allu2005@gmail.com");
		password.sendKeys("Maria962005");
		Thread.sleep(1000);
		submit.click();
		Thread.sleep(4000);
		Touch.click();
		ProdPage Product=new ProdPage(driver);
		return Product;
	
	}
	public void goTo() {         
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
	}
}
