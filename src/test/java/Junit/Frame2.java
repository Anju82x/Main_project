package Junit;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frame2 {
WebDriver driver;
	
	@Before
	
   public void setup() {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
        driver.navigate().to("https://ui.vision/demo/webtest/frames/");
        driver.manage().window().maximize();
 
	}
	@Test
	
	public void test()
	
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(20));
		
		//frame1
		 WebElement frame1 =driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		 driver.switchTo().frame(frame1);
		
		 WebElement input1 =driver.findElement(By.xpath("//input[@name='mytext1']"));
		 input1.sendKeys("Hello");
		 
		 driver.switchTo().defaultContent();
		 
		 //frame 2
		WebElement frame2 =driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		 driver.switchTo().frame(frame2);
		
		 WebElement input2 =driver.findElement(By.xpath("//input[@name='mytext2']"));
		 input2.sendKeys("Hai");
		 
		 driver.switchTo().defaultContent();
		 
		 //frame3
		 WebElement frame3 =driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		 driver.switchTo().frame(frame3);
		
		 WebElement input3 =driver.findElement(By.xpath("//form[@name='name3']//following::input"));
		 input3.sendKeys("Welcome");
		 
		 //form
		 WebElement form =driver.findElement(By.xpath("//iframe[@src='https://docs.google.com/forms/d/1yfUq-GO9BEssafd6TvHhf0D6QLDVG3q5InwNE2FFFFQ/viewform?embedded=true']"));
		 driver.switchTo().frame(form);
		 
		 WebElement button =driver.findElement(By.xpath("//div[@class='AB7Lab Id5V1']//following::div[3]"));
		 button.click();
		
		 WebElement textbox =driver.findElement(By.xpath("//div[@aria-label='Web Testing']"));
		 textbox.click();
		 
		 wait.until(ExpectedConditions.elementToBeSelected(By.xpath("//span[text()='Yes']")));
		
		 //WebElement drop =driver.findElement(By.xpath("//div[@jsname='wQNmvb']//following::div[2]"));
		 //drop.click();
		 
		 WebElement button1 =driver.findElement(By.xpath("//span[text()='Next']"));
		 button1.click();
		 
		 WebElement text =driver.findElement(By.xpath("//input[@class='whsOnd zHQkBf']"));
		 text.sendKeys("Hello world");
		 
		 WebElement text1 =driver.findElement(By.xpath("//textarea[@class='KHxj8b tL9Q4c']"));
		 text1.sendKeys("Iam from palakkad!...");
		
		 WebElement button2 =driver.findElement(By.xpath("//span[text()='Submit']"));
		 button2.click();
	
		 driver.switchTo().defaultContent();
		 
		 //frame 4
		WebElement frame4 =driver.findElement(By.xpath("//frame[@src='frame_4.html']"));
	    driver.switchTo().frame(frame4);
			
	    WebElement input4 =driver.findElement(By.xpath("//input[@name='mytext4']"));
		input4.sendKeys("Bye");
		
		driver.switchTo().defaultContent();
		
		//frame 5
		WebElement frame5 =driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
	    driver.switchTo().frame(frame5);
			
	    WebElement input5 =driver.findElement(By.xpath("//input[@name='mytext5']"));
		input5.sendKeys("Thank you!");
		 
	}
	
	@After
	
	public void quit()
	{
		driver.quit();
	}
}
