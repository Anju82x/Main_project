package Junit;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frame_handling {
	
WebDriver driver;
	
	@Before
	
   public void setup() {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
        driver.navigate().to("https://demo.automationtesting.in/Frames.html");
        driver.manage().window().maximize();
}
	
 @Test
 
 public void test() throws InterruptedException
 {
	 // frame 1
	 //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	 WebElement frame1 =driver.findElement(By.xpath("//iframe[@id='singleframe']"));
	 driver.switchTo().frame(frame1);
	
	
	 WebElement input =driver.findElement(By.xpath("//div[@class='col-xs-6 col-xs-offset-5']//following::input[1]"));
	 input.sendKeys("Hello");
	 Thread.sleep(3000);
	 driver.switchTo().defaultContent();
	
	 WebElement button =driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
	 button.click();
	
	//outer frame
	
	 WebElement frame2 =driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
	 driver.switchTo().frame(frame2);
	 
	 //inner frame
	 
	 WebElement frame3 =driver.findElement(By.xpath("//iframe[@style='float: left;height: 250px;width: 400px']"));
	 driver.switchTo().frame(frame3);
	 
	 WebElement input1 =driver.findElement(By.xpath("//div[@style='margin-top: 150px']//following::input"));
	 input1.sendKeys("Hii");
		
	 driver.switchTo().defaultContent();
	 	
 }
 
 @After
 
 public void exit()
 {
	 driver.quit();
 }
 
}

