package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Soft_Assertion {


	WebDriver driver;
	SoftAssert obj=new SoftAssert();
	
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
		driver.navigate().to("https://www.facebook.com/");
	}
@Test(priority = 0)
	
	public void search() 
	{
	
   String str="Facebook – log in or sign up";
   String str1= driver.getTitle();
   obj.assertNotEquals(str1, str);
   Boolean a= driver.findElement(By.xpath("//img[@alt='Facebook']")).isDisplayed();
	obj.assertFalse(a);
	obj.assertAll();
   
		
}
	@Test (priority = 1)
	
	public void create()
	{
		WebElement a= driver.findElement(By.xpath("//input[@id='email']"));
		obj.assertNotNull(a);
	}
	
	
}

