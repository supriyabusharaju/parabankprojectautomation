package com.parabank.ListenerUtility;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import BaseClassParaBank.UtilityClassObjectParaBank;

public class ListenerImplemenatationParaBank implements ITestListener,ISuiteListener {
    ExtentReports report;
    ExtentTest test; 

	@Override
	public void onStart(ISuite suite) {
	System.out.println("---SUITE EXECUTION STARTES---");
	String date = new Date().toString().replaceAll(" ","-").replaceAll(":","-");
	ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReports/reports"+" "+date+".html");
	spark.config().setDocumentTitle("PARABANK APPLICATION REPORTS");
	spark.config().setReportName("TEST REPORT-1");
	spark.config().setTheme(Theme.DARK);
	report = new ExtentReports();
	report.attachReporter(spark);
	report.setSystemInfo("OS", "Windows 11");
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("---SUITE EXECUTION FINISHED---");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+"--execution started---");
		  test = report.createTest(
	                result.getMethod().getMethodName());
		UtilityClassObjectParaBank.setTest(test);
		UtilityClassObjectParaBank.getTest().log(Status.INFO, "----EXECUTION STARTED---");
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+"--execution successful");	
		UtilityClassObjectParaBank.getTest().log(Status.PASS, "----EXECUTION SUCESSFUL---");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+"---execution failed ");
	   	UtilityClassObjectParaBank.getTest().log(Status.FAIL, "----EXECUTION FAILED---");
		TakesScreenshot ts=(TakesScreenshot)UtilityClassObjectParaBank.getDriver();
		String src=ts.getScreenshotAs(OutputType.BASE64);
		UtilityClassObjectParaBank.getTest().addScreenCaptureFromBase64String(src,result.getMethod().getMethodName());
		 UtilityClassObjectParaBank.test.remove();
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		 System.out.println(result.getMethod().getMethodName()+"==execution skipped ");
		 UtilityClassObjectParaBank.getTest().log(Status.SKIP, "---EXECUTION SKIPPED---");	
		 UtilityClassObjectParaBank.test.remove();
	}

}
