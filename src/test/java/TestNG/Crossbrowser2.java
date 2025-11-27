package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Crossbrowser2 {
	
WebDriver driver;
	WebDriverWait wait;
	@BeforeTest
	
	@Parameters("browser") 
	
	public void setup(String browser)
	{
		if(browser.equalsIgnoreCase("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver =new FirefoxDriver();
		}
		
	    else if(browser.equalsIgnoreCase("chrome"))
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
			driver.navigate().to("https://www.demoblaze.com/index.html#");
			driver.manage().window().maximize();
		}

		@Test(priority = 0)
		
		public void signup() throws InterruptedException
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			wait=new WebDriverWait(driver, Duration.ofSeconds(20));
			
			WebElement sign =driver.findElement(By.xpath("//a[text()='Sign up']"));
			sign.click();
			Thread.sleep(2000);
			
			WebElement user =driver.findElement(By.xpath("//input[@id='sign-username']"));
			user.sendKeys("Anju");
			Thread.sleep(2000);
			
			WebElement pass =driver.findElement(By.xpath("//input[@id='sign-password']"));
			pass.sendKeys("12345@");
			Thread.sleep(2000);
			
			WebElement button =driver.findElement(By.xpath("//button[text()='Sign up']"));
			button.click();
			Thread.sleep(2000);
			
			wait.until(ExpectedConditions.alertIsPresent());
			
			driver.switchTo().alert().accept();
			
			WebElement close =driver.findElement(By.xpath("//button[text()='Sign up']//preceding::button[1]"));
			close.click();
			
		}
		
		@Test (priority = 1)
		
		public void login() throws InterruptedException 
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			WebElement login =driver.findElement(By.xpath("//a[text()='Log in']"));
			login.click();
			Thread.sleep(2000);
			
			WebElement user1 =driver.findElement(By.xpath("//input[@id='loginusername']"));
			user1.sendKeys("Anju");
			Thread.sleep(2000);
			
			WebElement pass1 =driver.findElement(By.xpath("//input[@id='loginpassword']"));
			pass1.sendKeys("12345@");
			Thread.sleep(2000);
			
			WebElement button1 =driver.findElement(By.xpath("//button[text()='Log in']"));
		    button1.click();
		    Thread.sleep(2000);
		    
		    
		    wait.until(ExpectedConditions.alertIsPresent());
			
			
			driver.switchTo().alert().accept();

			WebElement close =driver.findElement(By.xpath("//button[text()='Log in']//preceding::button[1]"));
			close.click();
			
			
		
		
		}
}


