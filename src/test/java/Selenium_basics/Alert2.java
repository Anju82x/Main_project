package Selenium_basics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alert2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.findElement(By.xpath ("//button[@onclick='alertbox()']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		driver.findElement(By.xpath ("//button[@onclick='confirmbox()']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().dismiss();
		driver.findElement(By.xpath ("	//button[@onclick='promptbox()']")).click();
		Thread.sleep(3000);
		Alert a =driver.switchTo().alert();
        String str =a.getText();
        System.out.println(str);
        a.sendKeys("anju");
        a.dismiss();
			
	}

}
