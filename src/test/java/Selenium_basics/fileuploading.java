package Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class fileuploading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		
		WebElement file = driver.findElement(By.xpath("//input[@name='uploadfile_0']"));
		file.sendKeys("C:\\Users\\user1\\Desktop\\Simple.class");
		WebElement checkbox = driver.findElement(By.xpath("//input[@id='terms']"));
        checkbox.click();
        WebElement button = driver.findElement(By.xpath("//button[text()='Submit File']"));
        button.click();
     
	}

}
