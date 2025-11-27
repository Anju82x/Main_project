package TestNG;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class First_program {
	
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
		driver.navigate().to("https://www.demoblaze.com/index.html#");
	}

	@Test(priority = 0)
	
	public void first()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement a = driver.findElement(By.xpath("//a[text()='Samsung galaxy s6']"));
		a.click();
		WebElement b =driver.findElement(By.xpath("//a[text()='Add to cart']"));
		b.click();
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
		
}
	
	@Test
	public void second() throws IOException

	{
		WebElement c =driver.findElement(By.xpath("//a[text()='Cart']"));
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(c));
		c.click();
		File img =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	      FileUtils.copyFile(img, new File(".//Image//image.png"));
	}
	 
	@After
	
	public void close()
	{
		driver.quit();
	}
	
}

