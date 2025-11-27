package Junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DoubleClick {
	
	WebDriver driver;
	@Before
	
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	}

	@Test
	public void test() throws InterruptedException
	{
		Actions act =new Actions(driver);
		WebElement a =driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
		act.doubleClick(a);
		act.build().perform();
		
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		}
	
	@Test
	
	public void click() throws InterruptedException
	{
		Actions act =new Actions(driver);
		WebElement a1 =driver.findElement(By.xpath("//span[text()='right click me']"));
		act.contextClick(a1);
		act.build().perform();
		WebElement copy =driver.findElement(By.xpath("//span[text()='Copy']"));
		copy.click();
		
		
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		
	}
	
	
}
