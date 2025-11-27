package Practice;

import java.time.Duration;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample {

	WebDriver driver;
	
	@Before
	
	public void setup()

	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.navigate().to("https://demo.automationtesting.in/Register.html");
	}
	
	@Test
	
	public void Auto()
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement fn = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		fn.sendKeys("Anju");
		WebElement sn = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
		sn.sendKeys("C A");
		WebElement ad = driver.findElement(By.xpath("//textarea[@ng-model='Adress']"));
		ad.sendKeys("ABC Nivas kuzhalmannam");
		WebElement em = driver.findElement(By.xpath("//input[@type='email']"));
		em.sendKeys("abc@gmail.com");
		WebElement ph = driver.findElement(By.xpath("//input[@type='tel']"));
		ph.sendKeys("123546987");
		WebElement rd = driver.findElement(By.xpath("//input[@value='FeMale']"));
		rd.click();
		WebElement ch=driver.findElement(By.xpath("//input[@id='checkbox2']"));
		ch.click();
		WebElement ch1=driver.findElement(By.xpath("//input[@value='Hockey']"));
		ch1.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='msdd']"))).click();
	
		
	
		
	
		
		
	}
	
	}


