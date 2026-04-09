package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobject.CartPage;
import rahulshettyacademy.pageobject.CheckoutPage;
import rahulshettyacademy.pageobject.ConfirmationPage;
import rahulshettyacademy.pageobject.LandingPage;
import rahulshettyacademy.pageobject.OrderPage;
import rahulshettyacademy.pageobject.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

	public static WebDriver driver;

	static String AppUrl = "https://rahulshettyacademy.com/client/#/";
	String productName = "ZARA COAT 3";

	
	@Test(dataProvider= "getData",groups= {"Purchase"})
	public void submitOder(HashMap<String,String> input) throws InterruptedException {

	//public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	
		/*ChromeOptions options = new ChromeOptions();

//To set the zoom level in chromedriver as 90%

		options.addArguments("--force-device-scale-factor=0.9");

		options.addArguments("--high-dpi-support=1");

		driver = new ChromeDriver(options);

		driver.get(AppUrl);

		driver.manage().window().maximize();

		Thread.sleep(5000);

		/*driver.findElement(By.id("userEmail")).sendKeys("aappoh16@gmail.com");

		driver.findElement(By.id("userPassword")).sendKeys("Zaq12wsx");

		driver.findElement(By.id("login")).click();*/

		Thread.sleep(5000);
	//	LandingPage landingPage = new LandingPage(driver);
	//	landingPage.goTo();
		ProductCatalogue productCatalogue =landingPage.loginApplication(input.get("email"), input.get("password"));
		//landingPage.goTo();
		//ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage carPage = productCatalogue.goToCarPage();
		
		//CartPage carPage = new CartPage(driver);
		Boolean match = carPage.verifyProductDisplay(input.get("product"));

		Assert.assertTrue(match);
		CheckoutPage checkoutPage = carPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage =checkoutPage.submitOrder();
		String confirmationMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	
	}
	//To verify ZARA COAT 3 is displaying in orders page
	@Test(dependsOnMethods= {"submitOder"})
	public void orderHistoryTest() {
		// "ZARA COAT 3"
		ProductCatalogue productCatalogue =landingPage.loginApplication("aappoh16@gmail.com", "Zaq12wsx");
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
		
		
		
	}
	
	/*public String getScreenshot(String testCaseName) throws IOException {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
		
		
	}*/

	@DataProvider
	 public Object[][] getData() throws IOException {
		
		
		
		
		List<HashMap<String,String>> data =getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	

		}
	/*HashMap<String,String> map =new HashMap<String,String>();
	map.put("email", "aappoh16@gmail.com");
	map.put("password", "Zaq12wsx");
	map.put("product", "ZARA COAT 3");
	
	HashMap<String,String> map1 =new HashMap<String,String>();
	map1.put("email", "aappoh@gmail.com");
	map1.put("password", "Zaq12ws");
	map1.put("product", "iphone 13 pro");*/
}
