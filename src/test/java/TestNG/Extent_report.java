package TestNG;

import java.io.ObjectInputFilter.Status;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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

public class Extent_report {
	
	WebDriver driver;
	
	ExtentHtmlReporter report;
	ExtentTest test;
	ExtentReports extent;
	
	@BeforeTest
	
	public void start()
	{
		report= new ExtentHtmlReporter("./Report/myreport.html");
		report.config().setDocumentTitle("Automation Testing");
		report.config().setReportName("Functional Testing");
		report.config().setTheme(Theme.STANDARD);
		
		extent =new ExtentReports();
		extent.attachReporter(report);
		
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("TesterName", "Anju C A");
		extent.setSystemInfo("Browser", "Chrome");
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		
	}
	@Test
	
	public void test()
	{
		test =extent.createTest("Title Verify");
		String a=driver.getTitle();
		Assert.assertEquals(a, "Registeration");
	}
	
	@Test
	public void test2() 
	{
		test =extent.createTest("Logo Verify");
		Boolean a=driver.findElement(By.xpath("//img[@src='original.png']")).isDisplayed();
		Assert.assertTrue(a);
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
			test.log(com.aventstack.extentreports.Status.PASS, "Test case Failed" +result.getName());
		}
	}
	
	@AfterTest
	
	public void end() 
	{
		extent.flush();
		driver.quit();
	}

}

