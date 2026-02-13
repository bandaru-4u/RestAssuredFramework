package apiUtils;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkReporter;
	public ExtentReports reports;
	public ExtentTest test;

	String repName;

	public void onStart(ITestContext testContext) {
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repName = "Test Report-" + timeStamp + ".html";

		sparkReporter = new ExtentSparkReporter(".\\reports\\"+repName);

		sparkReporter.config().setDocumentTitle("RestAssuredAutomationProject");
		sparkReporter.config().setReportName("Pet Stores Users API");

		reports = new ExtentReports();
		reports.attachReporter(sparkReporter);
		reports.setSystemInfo("Environment", "QA");
		reports.setSystemInfo("Operating System", System.getProperty("os.name"));
	}

	public void onTestSuccess(ITestResult result) {
		test=reports.createTest(result.getMethod().getMethodName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());	
		test.log(Status.PASS, "Test Passed");
	}

	public void onTestFailure(ITestResult result)
	{test=reports.createTest(result.getMethod().getMethodName());
	test.assignCategory(result.getMethod().getGroups());
	test.createNode(result.getName());	
	test.log(Status.FAIL,"Test Failed");
	test.log(Status.FAIL,result.getThrowable().getMessage());
	}
	
	public void onFinish(ITestContext testtContext)
	{
		reports.flush();
	}
}
