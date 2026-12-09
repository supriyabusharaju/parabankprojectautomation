package com.parabank.WebDriverUtility;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtilityParaBank {
	//Maximize the window 
		public void maximizeWindow(WebDriver driver ) {
		driver.manage().window().maximize();	
		}
		//Minimize the window 
		public void minimizeWindow(WebDriver driver) {
			driver.manage().window().maximize();
		}
		//wait for page to load
		public void waitForPageLOad(WebDriver driver ,int time) {
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(time));
		}
		//ALERTS 
		public void accept_alert(WebDriver driver) {
			Alert alert = driver.switchTo().alert();
			alert.accept();
		}
		public void dismiss_alert(WebDriver driver) {
			Alert alert = driver.switchTo().alert();
			alert.dismiss();
		}	
	    public void get_text_alert(WebDriver driver) {
			Alert alert = driver.switchTo().alert();
			alert.getText();
		}
	    //AVOID NOTIFICATIONS FOR CHROME BROWSER
		public void avoid_notification_chrome() {
			ChromeOptions settings = new ChromeOptions();
			settings.addArguments("--disable-notifications");
			WebDriver driver = new ChromeDriver(settings);
		}
		//AVOID NOTIFICATIONS FOR EDGE BROWSER
		public void avoid_notification_edge() {
			EdgeOptions settings = new EdgeOptions();
			settings.addArguments("--disable-notifications");
			WebDriver driver = new EdgeDriver(settings);
		}
		//AVOID NOTIFICATIONS FOR FIREFOX BROWSER
		public void avoid_notification_firefox() {
		FirefoxOptions settings = new FirefoxOptions();
			settings.addArguments("--disable-notifications");
			WebDriver driver = new FirefoxDriver(settings);
		}
		//Method for Select class
			public void selectByIndex(WebElement webelement,int index) {
				Select sel = new Select(webelement);
				sel.selectByIndex(index);
			}
			public void selectByValue(WebElement webelement, String value ) {
				Select sel = new Select(webelement);
				sel.selectByValue(value);
			}
			public void selectByVisibleText(WebElement webelement, String text) {
				Select sel = new Select(webelement);
				sel.selectByValue(text);
			}
			public void selectByContainsVisibleText(WebElement webelement, String str) {
				Select sel = new Select(webelement);
				sel.selectByContainsVisibleText(str);
			}
			public void deSelectByIndex(WebElement webelement,int index) {
				Select sel = new Select(webelement);
				sel.deselectByIndex(index);
			}
			public void deSelectByValue(WebElement webelement, String value ) {
				Select sel = new Select(webelement);
				sel.deselectByValue(value);
			}
			public void deSelectByVisibleText(WebElement webelement, String text) {
				Select sel = new Select(webelement);
				sel.deselectByVisibleText(text);
			}
			public void deSelectByContainsVisibleText(WebElement webelement, String str) {
				Select sel = new Select(webelement);
				sel.deSelectByContainsVisibleText(str);
			}
			public void deSelectAll(WebElement webelement) {
				Select sel = new Select(webelement);
				sel.deselectAll();
			}
			public List<WebElement> getOptions(WebElement webelement){
				Select sel = new Select(webelement);
				return sel.getOptions();
			}
			public List<WebElement> getAllSelectedOptions(WebElement webelement){
				Select sel = new Select(webelement);
				return sel.getAllSelectedOptions();
			}
			public WebElement  getFirstSelectedOption(WebElement webelement) {
				Select sel = new Select(webelement);
				 return sel.getFirstSelectedOption();
			}
			public boolean isMultiple(WebElement webelement) {
				Select sel = new Select(webelement);
				 return sel.isMultiple();
			}

		//Method for Action class
		//Methods for mouse actions 
			public void doubleClick(WebDriver driver ,WebElement webelement ) {
				Actions act = new Actions(driver);
				act.doubleClick(webelement).perform();
			}
			public void clickAndHold(WebDriver driver,WebElement webelement) {
				Actions act =  new Actions(driver);
				act.clickAndHold(webelement).perform();
			}
			public void dragAndDrop(WebDriver driver,WebElement draggable,WebElement droppable ) {
				Actions act = new Actions(driver);
				act.dragAndDrop(draggable,droppable).perform();
			}
			public void moveToElement(WebDriver driver,WebElement target) {
				Actions act = new Actions(driver);
				act.moveToElement(target).perform();
			}
			public void contextClick(WebDriver driver,WebElement webelement) {
				Actions act = new Actions(driver);
				act.contextClick(webelement).perform();
			}
			public void scrollToElement(WebDriver driver,WebElement webelement) {
				Actions act = new Actions(driver);
				act.scrollToElement(webelement).perform();
			}
			public void scrollByAmount(WebDriver driver,int x,int y) {
				Actions act = new Actions(driver);
				act.scrollByAmount(x, y).perform();
			}
			//Method for Keyboard Actions
			public void sendKeys(WebDriver driver,WebElement webelement,String value) {
				Actions act = new Actions(driver);
				act.sendKeys(webelement, value);
			}
			//Method get all the window handles 
			public void getWindowHandles(WebDriver driver ) {
				Set<String> all_window_handles= driver.getWindowHandles();
				for(String win: all_window_handles) {
					System.out.println(win);
				}
			}
			//METHOD TO SWITCH BETWEEN THE WINDOWS 
			public void switchToWindowByTitle(WebDriver driver ,String title) {
				Set<String> all_window_handles= driver.getWindowHandles();
				for(String win: all_window_handles) {
					driver.switchTo().window(win);
					if(driver.getTitle().contains(title)) {
				break;
					}
				}
			}
			public void switchToImediateParentWindow(WebDriver driver ,String title,String parentwindowid) {
				Set<String> all_window_handles= driver.getWindowHandles();
				for(String win: all_window_handles) {
					if(parentwindowid!=win) {
						driver.switchTo().window(win);
					}
				}
			}
		//Methods for waits
		public void implicitWait(WebDriver driver,int time) {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
		}
		public WebElement explictWaitElementToBeClickable(WebDriver driver,WebElement webelement,int time) {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(time));
			return wait.until(ExpectedConditions.elementToBeClickable(webelement));
		}
		public boolean explictWaitElementToBeSelected(WebDriver driver,int time,WebElement webelement) {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(time));
			return wait.until(ExpectedConditions.elementToBeSelected(webelement));
		}
		public WebElement explictWait(WebDriver driver,int time,WebElement webelement) {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(time));
			return wait.until(ExpectedConditions.visibilityOf(webelement));
		}
		public void fluentWait(WebDriver driver,int time ,int polling_time) {
			FluentWait wait = new FluentWait(driver);
			wait.withTimeout(Duration.ofSeconds(time));
			wait.pollingEvery(Duration.ofSeconds(polling_time));
			wait.ignoring(NoSuchElementException.class);
		}
		//Switching between frames 
		public void switchFramesByIndex(WebDriver driver,int index) {
			driver.switchTo().frame(index);
		}
		public void switchFramesByName(WebDriver driver,String name_or_id) {
			driver.switchTo().frame(name_or_id);
		}
		
}
