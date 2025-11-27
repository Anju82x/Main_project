package Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Xpath3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com/reg/");
		driver.findElement(By.xpath("//div[@role='alert']//following::input[3]")).sendKeys("Anju");
		driver.findElement(By.xpath("//input[contains(@name,'last')]")).sendKeys("C A");
		driver.findElement(By.xpath("//input[@type='radio']// self::input[1]")).click();
		driver.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("1234567890");
		driver.findElement(By.xpath("//input[@type='password']//self::input")).sendKeys("abc#231");
		driver.findElement(By.xpath("//button[text()='Sign Up']")).click();
	}

}
