package TestNG;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class eBay {
	
WebDriver driver;
	
	@BeforeTest
	
	public void setup()

	{
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	
	public void url()
	{
		driver.navigate().to("https://www.ebay.com/");
	}
	
	@Test
	
	public void search() throws IOException, InterruptedException
	
	{
		
		String parent =driver.getWindowHandle();
		System.out.println(parent);
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	WebElement a =driver.findElement(By.xpath("//input[@placeholder='Search for anything']"));
	a.sendKeys("laptop");
	a.submit();
	WebElement b =driver.findElement(By.xpath("//input[@aria-label='16 GB']"));
	b.click();
	

	Set<String> id=driver.getWindowHandles();
	for(String window : id)
		
	{
		if(!parent.equalsIgnoreCase(window))
		{
			driver.switchTo().window(window);
			
			WebElement c =driver.findElement(By.xpath("//img[@data-defertimer='198']"));
			WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(c));
			Thread.sleep(3000);
			
			File img =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		    FileUtils.copyFile(img, new File(".//Image//pic.png"));
			driver.close();
		}
		
	}
	driver.switchTo().window(parent);
	String title =driver.getTitle();
	System.out.println(title);
	}
}


