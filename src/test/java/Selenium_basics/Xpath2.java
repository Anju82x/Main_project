package Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Xpath2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_detailse");
		driver.findElement(By.xpath("//form[@name='register_mail']//preceding::input[1]")).sendKeys("Anju");
		driver.findElement(By.xpath("//img[@id='crossImage']//following::input[1]")).sendKeys("anju05");
		
	}

}
