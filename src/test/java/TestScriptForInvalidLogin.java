import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.parabank.ExcelUtility.ExcelUtilityParaBank;

import BaseClassParaBank.BaseClassParaBank;
import ObjectRepositoryParaBank.ObjectRepositoryHomePage;
@Listeners(com.parabank.ListenerUtility.ListenerImplemenatationParaBank.class)
public class TestScriptForInvalidLogin  extends BaseClassParaBank{
@Test(groups = "smoke")
public void testScriptForInvalidLogin() throws Throwable {
	ObjectRepositoryHomePage hp = new ObjectRepositoryHomePage(driver);
	ExcelUtilityParaBank elib = new ExcelUtilityParaBank();
	int rows = elib.getRowCount("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_invalid.xlsx", "Sheet1");
	for(int i=1;i<=rows;i++) {
		String un= elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_invalid.xlsx", "Sheet1",i , 0);
		String pw = elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_invalid.xlsx", "Sheet1", i, 1);
		hp.Tologin(un, pw);
		String actualtitle="ParaBank | Error";
		String expectedtitle= driver.getTitle();
		Assert.assertEquals(actualtitle, expectedtitle);
		System.out.println("titles are matching");
	}
	
}
}
