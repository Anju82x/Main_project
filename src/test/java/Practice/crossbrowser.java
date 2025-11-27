package Practice;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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

public class crossbrowser {
	
	
	WebDriver driver;
	
	@BeforeTest
	
	@Parameters("browser")
	
	public void setup(String browser)

	{
		if(browser.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();	
	    }
		
		else 
		{
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();	
	    }
		
		
		
}
	@BeforeMethod
	
	public void url()
	{
		
		driver.navigate().to("https://www.ebay.com/");
	}
	
	@Test
	
	public void search() throws IOException
	
	{
		WebElement a =driver.findElement(By.xpath("//input[@title='Search']"));
		a.sendKeys("laptop");
		a.submit();
		
		File image =((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(image, new File("./screenshot.screen.png"));
	}
	
}
