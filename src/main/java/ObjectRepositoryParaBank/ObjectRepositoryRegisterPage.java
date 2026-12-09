package ObjectRepositoryParaBank;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ObjectRepositoryRegisterPage {
WebDriverWait wait= null;
	public ObjectRepositoryRegisterPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		wait= new WebDriverWait(driver, Duration.ofSeconds(3));
	}
	@FindBy(xpath="//input[@id='customer.firstName']")
	private WebElement firstname_element;
	
	@FindBy(xpath="//input[@id='customer.lastName']")
	private WebElement lastname_element;
	
	@FindBy(xpath="//input[@id='customer.address.street']")
	private WebElement address_element;
	
	@FindBy(xpath="//input[@id='customer.address.city']")
	private WebElement city_element;
	
	@FindBy(xpath="//input[@id='customer.address.state']")
	private WebElement state_element;
	
	@FindBy(xpath="//input[@id='customer.address.zipCode']")
	private WebElement zipcode_element;
	
	@FindBy(xpath="//input[@id='customer.phoneNumber']")
	private WebElement phonenumber_element;
	
	@FindBy(xpath="//input[@id='customer.ssn']")
	private WebElement ssn_element;
	
	@FindBy(xpath="//input[@id='customer.username']")
	private WebElement username_element;
	
	@FindBy(xpath="//input[@id='customer.password']")
	private WebElement password_element;
	
	@FindBy(xpath="//input[@id='repeatedPassword']")
	private WebElement confirm_element;
	
	@FindBy(xpath="//input[@value='Register']")
	private WebElement registerbutton_element;

	public WebElement getFirstname_element() {
		return firstname_element;
	}

	public WebElement getLastname_element() {
		return lastname_element;
	}

	public WebElement getAddress_element() {
		return address_element;
	}

	public WebElement getCity_element() {
		return city_element;
	}

	public WebElement getState_element() {
		return state_element;
	}

	public WebElement getZipcode_element() {
		return zipcode_element;
	}

	public WebElement getPhonenumber_element() {
		return phonenumber_element;
	}

	public WebElement getSsn_element() {
		return ssn_element;
	}

	public WebElement getUsername_element() {
		return username_element;
	}

	public WebElement getPassword_element() {
		return password_element;
	}

	public WebElement getConfirm_element() {
		return confirm_element;
	}

	public WebElement getRegisterbutton_element() {
		return registerbutton_element;
	}
	
	//method to enter data after clicking on the register link 
	public void userRegistration(String firstname,String lastname,int add,String city,String state,int zipcode,int phonenumber,int ssn,String username,String password,String confirm) {
		firstname_element.sendKeys(firstname);
		lastname_element.sendKeys(lastname);
		address_element.sendKeys(String.valueOf(add));
		city_element.sendKeys(city);
		state_element.sendKeys(state);
		zipcode_element.sendKeys(String.valueOf(zipcode));
		phonenumber_element.sendKeys(String.valueOf(phonenumber));
		ssn_element.sendKeys(String.valueOf(ssn));
		username_element.sendKeys(username);
		wait.until(ExpectedConditions.visibilityOf(username_element));
		password_element.sendKeys(password);
		confirm_element.sendKeys(confirm);
		registerbutton_element.click();
	}

	

	
}
