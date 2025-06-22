  package testCases;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.ResourceBundle;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class baseClass {
public static WebDriver driver;

public Logger log1;

public  ResourceBundle rs;

@BeforeClass
@Parameters({"Browser", "URL"})
public void openapplication(String br,String url) {
	if(br.equals("chrome")) {
		driver=new ChromeDriver();
	}
	else
	if(br.equals("edge")) {
		driver=new ChromeDriver();
	}
	driver.get(url);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	rs=ResourceBundle.getBundle("data");
	
	
	log1=Logger.getLogger("pos");
	PropertyConfigurator.configure("log4j.properties");
	
}

public String captureScreenshot(String tname) throws IOException {
	
	String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	
	TakesScreenshot ts= (TakesScreenshot)driver;
	File Sourse=ts.getScreenshotAs(OutputType.FILE);

	String Dest = System.getProperty("user.dir")+"\\Screenshot\\"+tname+"_"+timeStamp+".png";
	FileUtils.copyFile(Sourse, new File(Dest));
	
	return tname;
	
}



}
