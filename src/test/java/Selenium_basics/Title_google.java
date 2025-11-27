package Selenium_basics;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Title_google {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriverManager.chromedriver().setup();
      ChromeDriver driver =new ChromeDriver();
      driver.get("https://www.google.com/");
	String expect = "Google";
	String actual =driver.getTitle();
	System.out.println(actual);
	 if(expect.contentEquals(actual))
	{
		System.out.println("Title is match");
	}
	else
	{
		System.out.println("Title is not match");
	}
}
}


