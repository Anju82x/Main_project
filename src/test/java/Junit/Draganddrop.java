package Junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Draganddrop {
	WebDriver driver;
	
	@Before
	
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Static.html");
	}

 @Test
 public void drag()

{
	 Actions act =new Actions(driver);
		WebElement a =driver.findElement(By.xpath("//img[@id='node']"));
		WebElement a1 =driver.findElement(By.xpath("//div[@class='dragged']"));
		act.dragAndDrop(a,a1);
		act.build().perform();
		

}

}
