package rahulshettyacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobject.LandingPage;

public class BaseTest {

	public static WebDriver driver;

	public LandingPage landingPage;

	static String AppUrl = "https://rahulshettyacademy.com/client/#/";

	public WebDriver initializeDriver() throws InterruptedException, IOException {

		// properties class
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
				+ "/src/main/java/rahulshettyacademy/resources/GlobalData.properties");

		prop.load(fis);
		// using java ternery operator
		String browserName =System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");
		//String browserName = prop.getProperty("browser");

		if (browserName.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();

			// To set the zoom level in chromedriver as 90%

			options.addArguments("--force-device-scale-factor=0.9");

			options.addArguments("--high-dpi-support=1");
			
			WebDriverManager.chromedriver().setup();
			
			if(browserName.contains("headless")) {
				options.addArguments("headless");
			}
			

			driver = new ChromeDriver(options);

			driver.get(AppUrl);

		} else if (browserName.equalsIgnoreCase("FirFox")) {

			// FirFox
		} else if (browserName.equalsIgnoreCase("Edge")) {

			// Edge
		}

		Thread.sleep(5000);
		driver.manage().window().maximize();

		return driver;

	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApllication() throws InterruptedException, IOException {

		driver = initializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}

	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
		
		//Read json to string
		String jsonContent =FileUtils.readFileToString(new File(filePath), 
				StandardCharsets.UTF_8);
		
		//String to Hash jackson Datbind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>>data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		
		return data;
	}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
		
}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		driver.quit();
	}
}
