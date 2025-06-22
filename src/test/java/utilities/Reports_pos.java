package utilities;


import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


import testCases.baseClass;



public class Reports_pos implements ITestListener{

	public ExtentSparkReporter report;
	public ExtentReports extent;
	public ExtentTest test;
	
	//pre-defined methods (onStart,onTestSuccess,onTestFaiure,onTestSkipped,onFinish)
	
	public void onStart(ITestContext tr) {
	String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	String rename = "pos_report"+timeStamp+".html";
	
	report=new ExtentSparkReporter("C:\\Users\\ADMIN\\eclipse-workspace\\pos\\ExtentReport\\"+rename);
	
	
	report.config().setDocumentTitle("functional testing");
	report.config().setReportName("smoke");
	report.config().setTheme(Theme.DARK);
	
	
	extent = new ExtentReports();
	extent.attachReporter(report);
	
	extent.setSystemInfo("Username", "veeraswami");
	extent.setSystemInfo("Hostname", "Local Host");
	extent.setSystemInfo("OS", "Windows10");
	extent.setSystemInfo("Browser", "Chrome");
	extent.setSystemInfo("Environment", "QA");
	}
	
	public void onTestSuccess(ITestResult tr) {
		test = extent.createTest(tr.getName());
		
		test.log(Status.PASS, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREEN));
	}
	
	public void onTestFailure(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel(tr.getName(), ExtentColor.RED));
		

		
			
			try {
			String	impactlocation = new baseClass().captureScreenshot(tr.getName());
			test.addScreenCaptureFromPath(impactlocation);//add screenshot into the repoet
			
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
					
		
		
	}
	
	public void onTestSkipped(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel(tr.getName(), ExtentColor.YELLOW));
	}
	
	public void onFinish(ITestContext context) {
		extent.flush();
	}

}
