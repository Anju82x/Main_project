package Selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_detailse");
		
		WebElement day =driver.findElement(By.xpath("//div[@class='form-group']//following::select[1]"));
		Select daydrop =new Select(day);
		daydrop.selectByValue("21");
		
		WebElement month=driver.findElement(By.xpath("//select[@class='middle month']"));
		Select monthdrop =new Select(month);
		monthdrop.selectByVisibleText("NOV");
		
		WebElement year =driver.findElement(By.xpath("//select[@class='year']"));
		Select yeardrop =new Select(year);
		yeardrop.selectByIndex(14);
		
}
}
