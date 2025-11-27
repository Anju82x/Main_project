package Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Xpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Anju");
		driver.findElement(By.xpath ("//input [@placeholder='Last Name' or @ng-model='LastName']")).sendKeys("C A");
		driver.findElement(By.xpath ("//textarea[contains(@style,'position')]")).sendKeys("Kuzhalmannam,palakkad");
		driver.findElement(By.xpath("//input[starts-with(@ng-model,'Email')]")).sendKeys("anju@gmail.com");
		driver.findElement(By.xpath("//input [@type='tel' or @ng-model='Phone']")).sendKeys("1265439870");
		
	}

}
