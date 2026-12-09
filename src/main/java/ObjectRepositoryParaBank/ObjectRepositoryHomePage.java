package ObjectRepositoryParaBank;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ObjectRepositoryHomePage {

	public ObjectRepositoryHomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}
@FindBy(xpath="//input[@name='username']")
private WebElement username_element;

@FindBy(xpath="//input[@name='password']")
private WebElement password_element;

@FindBy(xpath="//input[@value='Log In']")
private WebElement loginbutton_element;

@FindBy(xpath="//a[contains(text(),'Register')]")
private WebElement registerlink_element;

public WebElement getUsername_element() {
	return username_element;
}

public WebElement getPassword_element() {
	return password_element;
}

public WebElement getLoginbutton_element() {
	return loginbutton_element;
}

public WebElement getRegisterlink_element() {
	return registerlink_element;
}

public void setRegisterlink_element(WebElement registerlink_element) {
	this.registerlink_element = registerlink_element;
}

public void Tologin(String user_name,String pass_word) {
	username_element.sendKeys(user_name);

	password_element.sendKeys(pass_word);
	System.out.println(pass_word);
	loginbutton_element.click();
	
}
public void ToClickRegisterlink( ) {
	registerlink_element.click();

	
}
}
