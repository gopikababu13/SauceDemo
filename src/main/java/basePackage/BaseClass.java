package basePackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BaseClass {

	public static WebDriver driver;
	public String url="https://www.saucedemo.com/";
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	@BeforeTest
	public void setupReportAndBrowser() {
		
		String reportPath =".\\Reports\\saucedemo.html";
		
		reporter=new ExtentSparkReporter(reportPath);
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Functional Test Report");
		reporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Host Name", "Local Host");
		extent.setSystemInfo("OS", "Windows 11");
		extent.setSystemInfo("Tester", "Gopika");
		extent.setSystemInfo("Browser", "Chrome");
	}
	
	@BeforeMethod
	public void browserLaunch() {
		driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
	}
	
	@AfterMethod
	public void handleTestResults(ITestResult result) throws IOException{
		String screenshotPath=screenshotMethod(driver, result.getName());
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, "Test Failed:"+result.getName());
			test.log(Status.FAIL, result.getThrowable());
			test.addScreenCaptureFromPath(screenshotPath);
		}else if(result.getStatus()==ITestResult.SKIP) {
			test.log(Status.SKIP, "Test Skipped: "+result.getName());
		}else if(result.getStatus()==ITestResult.SUCCESS) {
			test.log(Status.PASS, "Test Passed: "+result.getName());
		}
	}

	//close evrything
	
	@AfterTest
	public void teardown() {
		extent.flush();
	}
	
	// Screenshot method
	
	private String screenshotMethod(WebDriver driver, String screenshotName) throws IOException{
		// TODO Auto-generated method stub
		File src=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String destination="./Reports/screenshots/" +screenshotName + ".png";
		
		File dest=new File(destination);
		dest.getParentFile().mkdirs();
		FileHandler.copy(src, dest);
		
		return dest.getAbsolutePath();
	}
	
	
}
