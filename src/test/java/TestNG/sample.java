package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sample {
	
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
		driver.navigate().to("https://automationexercise.com/login");
	}

	@Test
	
	public void create()

{
		WebElement name=driver.findElement(By.xpath("//input[@placeholder='Name']"));
		name.sendKeys("Anju");
		WebElement email=driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
		email.sendKeys("anju25@gmail.com");
		WebElement sign=driver.findElement(By.xpath("//button[text()='Signup']"));
		sign.click();
		WebElement click=driver.findElement(By.xpath("//input[@value='Mrs']"));
		click.click();
		WebElement pass=driver.findElement(By.xpath("//input[@id='password']"));
		pass.sendKeys("1234@567");

		WebElement day =driver.findElement(By.xpath("//select[@id='days']"));
		Select daydrop =new Select(day);
		daydrop.selectByValue("21");
		
		WebElement month=driver.findElement(By.xpath("//select[@id='months']"));
		Select monthdrop =new Select(month);
		monthdrop.selectByVisibleText("November");
		
		WebElement year =driver.findElement(By.xpath("//select[@id='years']"));
		Select yeardrop =new Select(year);
		yeardrop.selectByIndex(23);
		
		WebElement box=driver.findElement(By.xpath("//input[@id='newsletter']"));
		box.click();
		
		WebElement first=driver.findElement(By.xpath("//input[@name='first_name']"));
		first.sendKeys("Anju");
		
		WebElement last=driver.findElement(By.xpath("//input[@name='last_name']"));
		last.sendKeys("C A");
		
		WebElement ad1=driver.findElement(By.xpath("//input[@name='address1']"));
		ad1.sendKeys("ABC Nivas, qrs(Po), xyz");
		
		WebElement country =driver.findElement(By.xpath("//select[@name='country']"));
		Select countrydrop =new Select(country);
		countrydrop.selectByVisibleText("India");
		
		WebElement state=driver.findElement(By.xpath("//input[@id='state']"));
		state.sendKeys("Kerala");
		
		WebElement city=driver.findElement(By.xpath("//input[@id='city']"));
		city.sendKeys("Palakkad");
		
		WebElement code=driver.findElement(By.xpath("//input[@id='zipcode']"));
		code.sendKeys("647852");
		
		WebElement num=driver.findElement(By.xpath("//input[@id='mobile_number']"));
		num.sendKeys("1234569805");
		
		//WebElement Acc=driver.findElement(By.xpath("//button[text()='Create Account']"));
		//Acc.click();
		
		
		}
}
