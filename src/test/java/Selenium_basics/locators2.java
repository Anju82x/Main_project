package Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class locators2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
		driver.findElement(By.id("name")).sendKeys("Anju");
		driver.findElement(By.id("email")).sendKeys("anju@gmail.com");
		driver.findElement(By.name("mobile")).sendKeys("9524871256");
		driver.findElement(By.name("subjects")).sendKeys("English");

	}

}
