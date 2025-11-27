package Junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class moveto {
	
WebDriver driver;
	
	@Before
	
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.get("https://www.ebay.com/");
	}
	
	@Test
	
	public void move() throws InterruptedException
	{
		Actions act =new Actions(driver);
		WebElement a=driver.findElement(By.xpath("//span[text()='Electronics']"));
		act.moveToElement(a);
		Thread.sleep(3000);
		
		WebElement b=driver.findElement(By.xpath("//a[text()='Headphones']"));
		act.moveToElement(b);
		Thread.sleep(3000);
		act.build().perform();
		
		
	}

}
