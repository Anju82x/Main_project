package Junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Navigation {
	
WebDriver driver;
	
	@Before
	
   public void setup() {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
        driver.navigate().to("https://www.ebay.com/");
	}
	
	@Test
	
	public void navigate() throws InterruptedException
	{
		WebElement a= driver.findElement(By.xpath("//input[@id='gh-ac']"));
		a.sendKeys("Laptop");
		a.submit();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
		Thread.sleep(3000);
		driver.navigate().refresh();
	}
	

}
