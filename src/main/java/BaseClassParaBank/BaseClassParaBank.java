package BaseClassParaBank;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.parabank.FileUtility.FileUtilityParaBank;

public class BaseClassParaBank {
	public WebDriver driver =null;
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("----BEFORE SUITE EXECUTION COMPLETED ");
	}
@BeforeClass
public void beforeClass() throws Throwable {
	//getting the browser info from the properties file
	FileUtilityParaBank flib= new FileUtilityParaBank();
	String BROWSER =flib.getDataFromPropertyFile("C:\\Users\\Lenovo\\Desktop\\data\\parabank_properties_file.properties","browser");
	//to launch the browser  
	if(BROWSER.equals("chrome")) {
		driver = new ChromeDriver();
	} else if(BROWSER.equals("firefox")) {
		driver =new FirefoxDriver();
	}else if(BROWSER.equals("edge")) {
		driver = new EdgeDriver();
	}
	UtilityClassObjectParaBank.setDriver(driver);
	//navigate to the url 
	//getting the  url info from the properties file
    String URL =flib.getDataFromPropertyFile("C:\\Users\\Lenovo\\Desktop\\data\\parabank_properties_file.properties", "url");
    driver.get(URL);
    System.out.println("BEFORE CLASS EXECUTION COMPLETED");
}
@BeforeMethod
public void beforeMethod() {
	System.out.println("BEFORE METHOD EXECUTION");
}
@AfterMethod
public void afterMethod() {
	System.out.println("AFTER METHOD EXECUTION");
}
@AfterClass
public void afterClass() {


    System.out.println("AFTER CLASS EXECUTION COMPLETED");
}
@AfterSuite
public void afterSuite() {
	
        driver.quit();
    
	System.out.println("AFTER SUITE EXCEUTION COMPLETED");
}
}
