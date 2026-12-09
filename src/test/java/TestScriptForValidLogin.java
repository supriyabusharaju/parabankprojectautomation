import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.parabank.ExcelUtility.ExcelUtilityParaBank;
import com.parabank.WebDriverUtility.WebDriverUtilityParaBank;

import BaseClassParaBank.BaseClassParaBank;
import ObjectRepositoryParaBank.ObjectRepositoryAccountsOverview;
import ObjectRepositoryParaBank.ObjectRepositoryHomePage;
@Listeners(com.parabank.ListenerUtility.ListenerImplemenatationParaBank.class)
public class TestScriptForValidLogin extends BaseClassParaBank {
	
@Test(groups="smoke")
public void testForValidLogin() throws Throwable {
ExcelUtilityParaBank elib = new ExcelUtilityParaBank();
	int get_last_row_count = elib.getRowCount("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_valid.xlsx","Sheet1" );

   ObjectRepositoryHomePage hp = new ObjectRepositoryHomePage(driver);
   ObjectRepositoryAccountsOverview ap = new ObjectRepositoryAccountsOverview(driver);
	for(int i =1;i<=get_last_row_count;i++) {
		String un=elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_valid.xlsx", "Sheet1", i, 0);
        String pw = elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_valid.xlsx", "Sheet1", i, 1);
	    hp.Tologin(un, pw);
	   ap.clickOnLogoutLink();
	}
	



	
}
}
