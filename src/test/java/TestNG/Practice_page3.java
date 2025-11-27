package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice_page3 {
	
WebDriver driver;
	
	@BeforeTest
		
		public void setup()

		{
		
			WebDriverManager.chromedriver().setup();
			driver =new ChromeDriver();
			driver.navigate().to("https://practice.expandtesting.com/test-cases/login");
			driver.manage().window().maximize();
		}
	
	@Test (priority = 0)
	public void navigate()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.navigate().to("https://practice.expandtesting.com/login");
		String expectUrl="https://practice.expandtesting.com/login";
		String actualUrl =driver.getCurrentUrl();
		Assert.assertEquals(actualUrl, expectUrl);
		
		
	}
	
	@Test (priority = 1)
	
	public void login() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement user =driver.findElement(By.xpath("//input[@id='username']"));
		user.sendKeys("practice");
		Thread.sleep(2000);
		
		WebElement pass =driver.findElement(By.xpath("//input[@name='password']"));
		pass.sendKeys("abc@123");
		Thread.sleep(2000);
		
		WebElement button =driver.findElement(By.xpath("//button[text()='Login']"));
		button.click();
		Thread.sleep(2000);	
		
	}

	
	@Test(priority = 2)
	public void test1()

      {
		WebElement text =driver.findElement(By.xpath("//b[text()='Your password is invalid!']"));
		String str=text.getText();
		Assert.assertTrue(str.contains("Your password is invalid!"));
		}
	
	@Test(priority = 3)
	public void url()

      {
		driver.getCurrentUrl();
		}
}


