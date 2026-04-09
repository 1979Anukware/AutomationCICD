package rahulshettyacademy.stepDefinitions;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Given.Givens;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobject.CartPage;
import rahulshettyacademy.pageobject.CheckoutPage;
import rahulshettyacademy.pageobject.ConfirmationPage;
import rahulshettyacademy.pageobject.LandingPage;
import rahulshettyacademy.pageobject.ProductCatalogue;

public class StepDefinitionImpl  extends BaseTest{

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	
	public ConfirmationPage confirmationPage;
	@Given(" I landed on Ecommerce Page")
	public void I_landed_On_Ecommerce_Page() throws InterruptedException, IOException {
		landingPage =launchApllication();
		
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username__and_password(String username, String password){
		 productCatalogue =landingPage.loginApplication(username, "password");
		
		
	}
	
	@When("^I add product (.+) to Cart$")
	public void I_add_product_to_cart(String productName) throws InterruptedException {
		
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}
	//(.+) when data is coming from example
	@When("^ Checkout (.+)and submit the order$")
	public void  Checkout_submit_the_order(String productName) throws InterruptedException {
CartPage carPage = productCatalogue.goToCarPage();
		
		//CartPage carPage = new CartPage(driver);
		Boolean match = carPage.verifyProductDisplay( productName);

		Assert.assertTrue(match);
		CheckoutPage checkoutPage = carPage.goToCheckout();
		checkoutPage.selectCountry("india");
		 confirmationPage =checkoutPage.submitOrder();
	}
	// put {String when there is constant message}
	@Then("{String} message is displayed on Configuration Page")
	public void message_displayed_confirmation_page(String string) {
		
		String confirmationMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase(string));
		driver.close();
		
	}
	@Then("^\"([^\"]*}\") message is displayed$")
	public void something_message_is_displayedd(String strArg1) {
		
		Assert.assertEquals("Incorrect email or password",landingPage.getErrorMessage());
		driver.close();
	}
	
}
