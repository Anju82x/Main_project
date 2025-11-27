package Junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Secondprogram {
	
	WebDriver driver;
	
	@Before
	
   public void setup() {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
	}
	
	@Test
	
	public void search () 
	{
		WebElement a1= driver.findElement(By.xpath("//input[@id='name']//self::input"));
		a1.sendKeys("Anju");
		WebElement a2= driver.findElement(By.xpath("//input[@id='name']//following::input[1]"));
		a2.sendKeys("abc21@gmail.com");
		WebElement a3= driver.findElement(By.xpath("//input[@name='gender']//following::input[1]"));
		a3.click();
		WebElement a4= driver.findElement(By.xpath("//input[contains(@id,'mobile')]"));
		a4.sendKeys("1234569874");
		WebElement a5= driver.findElement(By.xpath("//input[starts-with(@id,'sub')]"));
		a5.sendKeys("English");
		WebElement a6= driver.findElement(By.xpath("//input[@class='form-check-input mt-0']//following::input[8]"));
		a6.click();
		WebElement a7= driver.findElement(By.xpath("//input[starts-with(@type,'fil')]"));
	    a7.sendKeys("C:\\Users\\user1\\Desktop\\Simple.class");
	    WebElement a8 =driver.findElement(By.xpath("//textarea[@class='form-control']"));
	    a8.sendKeys("ABC Nivas,kuzhalmannam,Palakkad");
	    //dropdown
	    WebElement a9 =driver.findElement(By.xpath("//select[@id='state']"));
	    Select state =new Select(a9);
	    state.selectByVisibleText("Rajasthan");
	    WebElement a10 =driver.findElement(By.xpath("//select[@id='city']"));
	    Select city =new Select(a10);
	    city.selectByVisibleText("Lucknow");
	  
	}
	
	@After
	
	public void exit()
	{
		driver.quit();
	}	

}
