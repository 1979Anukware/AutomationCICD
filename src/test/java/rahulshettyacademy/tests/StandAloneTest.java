package rahulshettyacademy.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobject.LandingPage;

/*public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		
		
		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("aappoh16@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Zaq12wsx");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		//using stream to iterate
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
				 
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		//prod.findElement(By.xpath(".//div[@class='card-body']/button[2]")).click();
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container ")));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(cartProduct ->cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		//using Action class to enter country name
		Actions a = new Actions(driver);
		
		
		a.sendKeys(driver.findElement(By.cssSelector(".form-group input")), "India").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results ")));
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		driver.findElement(By.cssSelector(".action__submit ")).click();
		String confirmMessage =  driver.findElement(By.cssSelector("hero-primary")).getText();
		//Assert.assertEquals(confirmMessage, "Thankyou for the order.");
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));

	}

}*/

public class StandAloneTest {
	public static void main(String[] args) throws InterruptedException {
		String productName = "ADIDAS ORIGINAL";
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver(options);
		
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.manage().window().maximize();
		 driver.get("https://rahulshettyacademy.com/client"); //LandingPage
		 LandingPage landingPage = new LandingPage(driver);
		 driver.findElement(By.id("userEmail")).sendKeys("aappoh16@gmail.com");
			driver.findElement(By.id("userPassword")).sendKeys("Zaq12wsx");
			driver.findElement(By.id("login")).click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
			List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		// List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'mb-3')]"));
		 WebElement prod = products.stream().filter(product->
		product.findElement(By.xpath(".//div[@class='card-body']//b")).getText().equals(productName)).findFirst().orElse(null);
		 prod.findElement(By.xpath(".//div[@class='card-body']/button[2]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		 //ng-animating
		 wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		Thread.sleep(2000);
		 driver.findElement(By.cssSelector("[routerlink*='cart']")).click(); List
		 <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		  Boolean match = cartProducts.stream().anyMatch(cartProduct->
		 cartProduct.getText().equalsIgnoreCase(productName));
		 Assert.assertTrue(match); driver.findElement(By.cssSelector(".totalRow button")).click(); 
				
		Actions a = new Actions(driver);

		a.sendKeys(driver.findElement(By.cssSelector(".form-group input")), "India").build().perform();
		// a.sendKeys(driver.findElement(By.cssSelector("[placeholder='SelectCountry']")), "india").build().perform();
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		 driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		 driver.findElement(By.cssSelector(".action__submit")).click(); 
		 String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		 Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		 driver.quit();
	}
}
