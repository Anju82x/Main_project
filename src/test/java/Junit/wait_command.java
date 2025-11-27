package Junit;

import java.sql.Driver;
import java.time.Duration;

import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class wait_command {
	
	WebDriver driver;
	
@Before
	
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.get("https://www.ebay.com/");
	}
	

	//implicit wait

	driver.manage().timeouts().implicitly(Duration.ofSeconds(20));
	
	//explicit wait
	
	WebElement submit =driver.findElement(By.xpath(" "));
	
	WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
	wait.until(ExpectedConditions.elementToBeClickable(submit));
	submit.click();
	
	wait.until(ExpectedConditions.elementToBeSelected(By.xpath(" ")));
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(" ")));
	
	wait.until(ExpectedConditions.alertIsPresent());
	
	wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath(" ")));

}
}
