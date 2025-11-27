package Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.sun.tools.javac.util.List;

import io.github.bonigarcia.wdm.WebDriverManager;

public class findelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		
		java.util.List<WebElement> a =driver.findElements(By.tagName("a"));
		System.out.println(a.size());
		for(WebElement link : a)
		{
			System.out.println(link.getAttribute("href"));
			System.out.println(link.getText());
		}
		
		java.util.List<WebElement> ab = driver.findElements(By.tagName("img"));
		System.out.println(ab.size());
		for(WebElement link1 : ab)
		{
			System.out.println(link1.getAttribute("src"));
			System.out.println(link1.getText());

	}

}
}
