package TestNG;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Window_switching {
	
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
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@Test
	public void set()
	{
		//to get the window id of first window
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String parent =driver.getWindowHandle();
		System.out.println(parent);
		
		WebElement link =driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']"));
		link.click();
		
		//to get the window ids in browser 
		Set<String> windowsid=driver.getWindowHandles();
		for(String window : windowsid)
		{
			if(!parent.equalsIgnoreCase(window))
			{
				driver.switchTo().window(window);
				driver.findElement(By.xpath("//input[@type='email']")).sendKeys("abc@gmail.com");
				driver.close();
			}
		}
		driver.switchTo().window(parent);
		String title =driver.getTitle();
		System.out.println(title);
		}
}
