package extentreport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class extentreportdemo {
	
static ExtentReports extent;
static ExtentSparkReporter spark;

@BeforeClass
public void starttest() {
	extent=new ExtentReports();
	spark=new ExtentSparkReporter("target/spark.html");
}

@Test
public void extenttest() {
	spark.config().setTheme(Theme.DARK);
	spark.config().setDocumentTitle("AutomationReport");
	spark.config().setReportName("ReportDemo");
	
	extent.attachReporter(spark);
	
	//create a test node in the report
	ExtentTest test=extent.createTest("Login Test").assignAuthor("janu").assignCategory("regression").assignDevice("Chrome");
	test.pass("login test successfull");
	test.info("url loaded");
	test.pass("login test completed successfully");
	
	//create another test node in the report
	ExtentTest test1=extent.createTest("Login Test").assignAuthor("janu").assignCategory("smoke").assignDevice("Chrome");
	test1.pass("homepage successfull");
	test1.info("value entered");
	test1.pass("home page test fails");
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.google.com");
	if(driver.getTitle().equals("Google"))
	{
		test.log(Status.PASS,"navigated to the specified url");
	}
	else
	{
		test.log(Status.FAIL,"test failed");	
	}
	
	driver.quit();
   }
@AfterMethod
public void teardown() {
	extent.flush();
}
}
