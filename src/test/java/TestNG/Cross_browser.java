package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Cross_browser {
	
	WebDriver driver;
	
	@BeforeTest
	
	@Parameters("browser") //to pass name of the parameter to test method
	
	public void setup(String browser)  //(String browser) parameter passed
	{
		if(browser.equalsIgnoreCase("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver =new FirefoxDriver();
		}
		
		else if (browser.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver =new ChromeDriver();
		}
		else 
		{
			WebDriverManager.edgedriver().setup();
			driver =new EdgeDriver();
		}
	}
		
		@BeforeMethod
		
		public void url()
		{
			driver.navigate().to("https://www.facebook.com/");
		}

		@Test
		
		public void create()

	{
			WebElement name=driver.findElement(By.xpath("//input[@name='email']"));
			name.sendKeys("Anju");
		
	}

}
