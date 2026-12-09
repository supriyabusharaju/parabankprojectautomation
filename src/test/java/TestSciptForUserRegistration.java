import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.parabank.ExcelUtility.ExcelUtilityParaBank;

import BaseClassParaBank.BaseClassParaBank;
import ObjectRepositoryParaBank.ObjectRepositoryHomePage;
import ObjectRepositoryParaBank.ObjectRepositoryRegisterPage;
@Listeners(com.parabank.ListenerUtility.ListenerImplemenatationParaBank.class)
public class TestSciptForUserRegistration extends BaseClassParaBank{
	
	
@Test(groups="smoke")
public void testForUserRegistration() throws Throwable {
	ExcelUtilityParaBank elib = new ExcelUtilityParaBank();
	ObjectRepositoryHomePage hp = new ObjectRepositoryHomePage(driver);
	hp.ToClickRegisterlink();
	String actual_title= driver.getTitle();
	String expected_title="ParaBank | Register for Free Online Account Access";
	Assert.assertEquals(actual_title,expected_title);
	System.out.println("titles are matching after clicking the register link in the home page ");
    Random random = new Random();
	int last_rowcount = elib.getRowCount("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_user_registration.xlsx","Sheet1");
	 ObjectRepositoryRegisterPage rp = new ObjectRepositoryRegisterPage(driver);
	for(int i =0;i<last_rowcount;i++) {
	       int number = random.nextInt(900000) + 100000;
		String fn=elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_user_registration.xlsx", "Sheet1", 1, 0);
        String ln = elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_user_registration.xlsx", "Sheet1", 1, 1);
	   int add = random.nextInt(900000) + 100000;
	   String city=elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_user_registration.xlsx", "Sheet1", 1, 2);
	   String sta=elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_user_registration.xlsx", "Sheet1", 1, 3);
	   int zc=random.nextInt(900000) + 100000;
	   int pn=random.nextInt(900000) + 100000;
	   int ssn=random.nextInt(900000) + 100000;
	   String un=elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_user_registration.xlsx", "Sheet1", 1, 4);
	   String un_1 = un+random.nextInt(900000)+100000;
	   System.out.println(un_1);
	   String pw=elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_user_registration.xlsx", "Sheet1", 1, 5);
	   System.out.println(pw);
	   String con=elib.getDataFromExcel("C:\\Users\\Lenovo\\Desktop\\data\\parabankdata_user_registration.xlsx", "Sheet1", 1, 6);	
	  rp.userRegistration(fn, ln, add, city, sta, zc, pn, ssn, un_1, pw, con);
	  
	}
	

}
}
