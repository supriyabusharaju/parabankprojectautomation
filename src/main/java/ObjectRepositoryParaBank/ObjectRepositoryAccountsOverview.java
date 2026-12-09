package ObjectRepositoryParaBank;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ObjectRepositoryAccountsOverview {
public ObjectRepositoryAccountsOverview(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
@FindBy(xpath="//a[text()='Log Out']")
private WebElement logout_element;

public WebElement getLogout_element() {
	return logout_element;
}

public void clickOnLogoutLink() {
	logout_element.click();
}

}
