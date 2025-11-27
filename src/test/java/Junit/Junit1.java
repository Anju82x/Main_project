package Junit;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Junit1 {

		WebDriver driver;
		
		@Before
		
		public void setup()

		{
			WebDriverManager.chromedriver().setup();
			driver =new ChromeDriver();
			driver.get("https://www.ebay.com/");
		}
		
		@Test
		
		public void search()
		{		
		WebElement a= driver.findElement((By.xpath("//input[@id='gh-ac']")));
		a.sendKeys("laptop");
		a.submit();

	}
		
		@Test
		public void screenshot() throws IOException {
			File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenshot, new File(".//screenshot//screen.png"));
		}
	@After
	public  void exit()

	{
		driver.quit();
	}

}

