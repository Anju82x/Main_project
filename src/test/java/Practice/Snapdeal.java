package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Snapdeal {
	
	WebDriver driver;
	
	@BeforeTest
	
	public void setup()

	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		
	}
	
	@BeforeMethod
	public void url()
	{
		driver.navigate().to("https://www.snapdeal.com/");
	}
	
	@Test
  public void create()
  {
		
		String parent=driver.getWindowHandle();
		System.out.println(parent);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement search =driver.findElement(By.xpath("//input[@class='search-box-input']"));
		search.sendKeys("saree");
		search.submit();
		
  }
}
