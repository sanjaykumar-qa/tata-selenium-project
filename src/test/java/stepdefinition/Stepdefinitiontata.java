package stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.LandTata;
import pages.ProdPage;

public class Stepdefinitiontata {
	WebDriver driver;
	LandTata login;
	ProdPage Product;
	CartPage headcart;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Given("logged in with username and password")
	public void logged_in_with_username_and_password() throws InterruptedException {
		login = new LandTata(driver);
        login.goTo();                 // open URL
        Product = login.Login();
	}

	@When("I add product to cart")
	public void i_add_product_to_cart() throws InterruptedException {
		Thread.sleep(2000);
		headcart = Product.addtocart();
	}

	@And("click product placeorderbtn and click purchase option cartpage")
	public void click_product_placeorderbtn_and_click_purchase_option_cartpage() {
		headcart.gotoCheck();   // fill details & purchase
        String msg = headcart.getConformationMessage();
        System.out.println("Order Message: " + msg);
		
	}


	@Then("quit on the webpage")
	public void quit_on_the_webpage() {
		driver.quit();
	}

}

	