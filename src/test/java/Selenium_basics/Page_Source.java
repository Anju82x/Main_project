package Selenium_basics;

import org.openqa.selenium.chrome.ChromeDriver;

import com.github.dockerjava.api.model.Driver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Page_Source {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://www.google.com/");
	
	String actual = driver.getPageSource();
     //System.out.println(actual);
	 if(actual.contains("Gmail"))
	{
		System.out.println("contains");
	}
	else
	{
		System.out.println("Not contains");
	}
	
}
}

