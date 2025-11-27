package Selenium_basics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alert1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		driver.findElement(By.xpath ("//button[@onclick='showAlert()']")).click();
		driver.switchTo().alert().accept();
		driver.findElement(By.xpath ("//button[@onclick='myDesk()']")).click();
		driver.switchTo().alert().dismiss();
		driver.findElement(By.xpath ("//button[@onclick='myPromp()']")).click();
		 Alert a =driver.switchTo().alert();
        String str =a.getText();
        System.out.println(str);
        a.sendKeys("anju");
        a.dismiss();

	}

}
