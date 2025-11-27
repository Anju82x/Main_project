package Junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test1 {
WebDriver driver;
	
	@Before
	
   public void setup() {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
        driver.navigate().to("https://artoftesting.com/samplesiteforselenium");
}
	
	@Test

	public void test() throws InterruptedException
	{
		Actions act =new Actions(driver);
		WebElement a=driver.findElement(By.xpath("//input[@id='fname']"));
		a.sendKeys("Anju");
		WebElement a1=driver.findElement(By.xpath("//button[@type='button']"));
		a1.click();
		WebElement b=driver.findElement(By.xpath("//button[@id='dblClkBtn']"));
		act.doubleClick(b);
		act.build().perform();
		driver.switchTo().alert().accept();
		Thread.sleep(2000);	
		WebElement c=driver.findElement(By.xpath("//input[@value='female']"));
		c.click();
		WebElement d=driver.findElement(By.xpath("//input[@class='Automation']"));
		d.click();
		WebElement course=driver.findElement(By.xpath("//select[@id='testingDropdown']"));
		Select course1=new Select(course);
		course1.selectByVisibleText("Manual Testing");
		WebElement e=driver.findElement(By.xpath("//button[@onclick='generateAlertBox()']"));
		e.click();
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		WebElement f=driver.findElement(By.xpath("//button[@onclick='generateConfirmBox()']"));
		f.click();
		driver.switchTo().alert().dismiss();
		Thread.sleep(2000);
		WebElement g=driver.findElement(By.xpath("//img[@id='myImage']"));
		WebElement g1=driver.findElement(By.xpath("//div[@id='targetDiv']"));
		act.dragAndDrop(g, g1);
		act.build().perform();
		
	}
	
	@After
	public  void exit()

	{
		driver.quit();
	}

	
}
