package Junit;

import java.awt.event.ActionEvent;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MovetoElement {
	
	WebDriver driver;
	
	@Before
	
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
	}
	
	@Test
	public void move() throws InterruptedException
	{
		Actions act =new Actions(driver);
		WebElement a=driver.findElement(By.xpath("//a[text()='Interactions ']"));
		act.moveToElement(a);
		
		WebElement a1=driver.findElement(By.xpath("//a[text()='Drag and Drop']"));
		act.moveToElement(a1);
		
		act.build().perform();
		
		WebElement s =driver.findElement(By.xpath("//a[text()='Static']"));
		s.click();
	
		Thread.sleep(5000);
	}
}
