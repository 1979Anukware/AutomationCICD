package rahulshettyacademy.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobject.CartPage;
import rahulshettyacademy.pageobject.CheckoutPage;
import rahulshettyacademy.pageobject.ConfirmationPage;
import rahulshettyacademy.pageobject.LandingPage;
import rahulshettyacademy.pageobject.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	public static WebDriver driver;

	static String AppUrl = "https://rahulshettyacademy.com/client/#/";
	
	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void loginErrorvalidation() throws InterruptedException {

		String productName = "ZARA COAT 3";

		
		ProductCatalogue productCatalogue =landingPage.loginApplication("aappoh16@gmail.com", "Zaq12wsxh");
		//div[aria-label='Incorrect email or password.']
		Assert.assertEquals("Incorrect email or password",landingPage.getErrorMessage());
	}	
				
		@Test
		
		
		public void producterroevalidation() throws InterruptedException{
			
			String productName = "ZARA COAT 3";
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		ProductCatalogue productCatalogue =landingPage.loginApplication("aappoh@gmail.com", "Zaq12wsx");
		//landingPage.goTo();
		//ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage carPage = productCatalogue.goToCarPage();
		
		//CartPage carPage = new CartPage(driver);
		Boolean match = carPage.verifyProductDisplay("ZARA COAT 33");

		Assert.assertFalse(match);
		
		}
	

}
