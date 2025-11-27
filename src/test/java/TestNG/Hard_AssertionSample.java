package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Hard_AssertionSample {
	
	WebDriver driver;
	
@BeforeTest
	
	public void setup()

	{
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.navigate().to("https://automationexercise.com/login");
		driver.manage().window().maximize();
	}
	
	
	@Test (priority = 0)
	public void create()
   {
		WebElement name=driver.findElement(By.xpath("//input[@placeholder='Name']"));
		name.sendKeys("Anju");
		WebElement email=driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
		email.sendKeys("anju25@gmail.com");
		WebElement sign=driver.findElement(By.xpath("//button[text()='Signup']"));
		sign.click();	
		
		String url= driver.getCurrentUrl();
		   String str= "signup";
		   Boolean word =url.contains(str);
		   Assert.assertTrue(word);
	}
	
	@Test (priority = 1)
	
	public void check()
	{
		Boolean a= driver.findElement(By.xpath("//img[@src='/static/images/home/logo.png']")).isDisplayed();
		Assert.assertTrue(a);	
	}
	
@Test (priority = 2)
	
	public void button()
	{
	 
		WebElement radio= driver.findElement(By.xpath("//input[@value='Mrs']"));
		Boolean enabled= radio.isEnabled();
		Assert.assertTrue(enabled);	
	}
}


	
	


