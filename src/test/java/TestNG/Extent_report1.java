package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Extent_report1 {

WebDriver driver;
	
	ExtentHtmlReporter report;
	ExtentTest test;
	ExtentReports extent;
	
	@BeforeTest
	
	public void start()
	{
		report= new ExtentHtmlReporter("./Report/myreport1.html");
		report.config().setDocumentTitle("Automation Testing");
		report.config().setReportName("Functional Testing");
		report.config().setTheme(Theme.DARK);
		
		extent =new ExtentReports();
		extent.attachReporter(report);
		
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("TesterName", "Anju C A");
		extent.setSystemInfo("Browser", "Chrome");
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://practice.expandtesting.com/test-cases/login");
		driver.manage().window().maximize();
		
	}
	
	@Test (priority = 0)
	public void navigate()
	{
		test =extent.createTest("Url Verify");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.navigate().to("https://practice.expandtesting.com/login");
		String expectUrl="https://practice.expandtesting.com/login";
		String actualUrl =driver.getCurrentUrl();
		Assert.assertEquals(actualUrl, expectUrl);
}
@Test (priority = 1)
	
	public void login() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		test =extent.createTest("Login");
		WebElement user =driver.findElement(By.xpath("//input[@id='username']"));
		user.sendKeys("practice");
		Thread.sleep(2000);
		
		WebElement pass =driver.findElement(By.xpath("//input[@name='password']"));
		pass.sendKeys("SuperSecretPassword!");
		Thread.sleep(2000);
		
		WebElement button =driver.findElement(By.xpath("//button[text()='Login']"));
		button.click();
		Thread.sleep(2000);	
}
@Test (priority = 2)
public void check()
{
	test =extent.createTest("String Verify");
	String url= driver.getCurrentUrl();
	   String str= "/secure";
	   Boolean word =url.contains(str);
	   Assert.assertTrue(word);
}

@Test(priority = 3)
public void test()

  {
	test =extent.createTest("Text Verify");
	WebElement text =driver.findElement(By.xpath("//b[text()='You logged into a secure area!']"));
	String str=text.getText();
	Assert.assertTrue(str.contains("You logged into a secure area!"));
	}

@Test(priority = 4)
public void Logout()
{
	test =extent.createTest("Logout Verify");

WebElement btn =driver.findElement(By.xpath("//i[@class='icon-2x icon-signout']"));
Assert.assertTrue(btn.isDisplayed());
 
}

@AfterMethod

public void browserclose(ITestResult result) 
{
	if(result.getStatus()==ITestResult.FAILURE)
	{
		test.log(com.aventstack.extentreports.Status.FAIL, "Test case Failed" +result.getName());
		test.log(com.aventstack.extentreports.Status.FAIL, "Test case Failed" +result.getThrowable());
	}
	else if (result.getStatus()==ITestResult.SKIP)
	{
		test.log(com.aventstack.extentreports.Status.SKIP, "Test case Skipped" +result.getName());
		test.log(com.aventstack.extentreports.Status.SKIP, "Test case Skipped" +result.getThrowable());
	}
	else if (result.getStatus()==ITestResult.SUCCESS)
	{
		test.log(com.aventstack.extentreports.Status.PASS, "Test case Pass" +result.getName());
	}
}

@AfterTest

public void end() 
{
	extent.flush();
	driver.quit();
}

}
