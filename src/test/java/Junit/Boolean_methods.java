package Junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Boolean_methods {
WebDriver driver;
	
	@Before
	
   public void setup() {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
        driver.navigate().to("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
    @Test
    
    public void bolean()

    {
    	boolean a=driver.findElement(By.xpath("//img[@alt='Rediffmail']")).isDisplayed();
    	System.out.println("The image is displayed=" +a);
    	WebElement b =driver.findElement(By.xpath("//input[@value='f']//self::input"));
    	b.click();
    	boolean b1=driver.findElement(By.xpath("//input[@value='f']//self::input")).isSelected();
    	System.out.println("The element is selected=" +b1);
    	boolean c=driver.findElement(By.xpath("//select[@id='country']")).isEnabled();
    	System.out.println("The element is enabled=" +c);
   
    	
    }
	
}
