package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class searchfunctionality {
	
	private WebDriver driver;
	
	@FindBy(xpath="//span[@class='commonModal__close']")
	WebElement loginpopupcloseicon;
	
	@FindBy(xpath="//div[@class='tp-dt-header-icon'][position()=2]")
	WebElement chatbotpopupclose;
	
	@FindBy(xpath="//div[@class='tooltipInfo']")
	WebElement tooltipclose;
	
	@FindBy(id="fromCity")
	WebElement fromdropdown;
	
	@FindBy(xpath = "//p[text()='Rajiv Gandhi International Airport']")
	WebElement departurelocation;
	
	@FindBy(id="toCity")
	WebElement todropdown;
	
	@FindBy(xpath = "//p[text()='Indira Gandhi International Airport']")
	WebElement destinationlocation;
	
	@FindBy(xpath = "//div[@class='DayPicker-Day' and @aria-label='Tue Dec 30 2025']")
	WebElement dateselect;
	
	@FindBy(xpath = "//span[text()='Travellers & Class']")
	WebElement travellandclassdropdown;
	
	@FindBy(xpath = "(//ul[@class='guestCounter font12 darkText gbCounter']//li[3])[position()=1]")
	WebElement selectnoofpassengers;
	
	@FindBy(xpath="//button[text()='APPLY']")
	WebElement applybtn;
	
	@FindBy(xpath="//a[text()='Search']")
	WebElement searchbtn;
	
	public searchfunctionality(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void closeloginpopup() {
		if(loginpopupcloseicon.isDisplayed()) {
			loginpopupcloseicon.click();
		}
	}
	
	public void closebotpopup() {
		if(chatbotpopupclose.isDisplayed()) {
			chatbotpopupclose.click();
		}
	}
	
	public void tooltipclose() {
		if(tooltipclose.isDisplayed()) {
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("document.elementFromPoint(500,350).click();");
		}
	}
	
	public void fromdropdown() {
		fromdropdown.click();
	}
	
	public void departurelocation() {
		departurelocation.click();
	}
	
	public void todropdown() {
		todropdown.click();
	}
	
	public void destinationlocation() {
		destinationlocation.click();
	}
	
	public void dateselect() {
		dateselect.click();
	}
	
	public void travelandclassdropdown() {
		travellandclassdropdown.click();
	}
	
	public void noofpassengers() {
		selectnoofpassengers.click();
	}
	
	public void apply() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(500, 400);"); 
		applybtn.click();
	}
	
	public void search() {
		
		searchbtn.click();
		String currentUrl = driver.getCurrentUrl();
		JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript(
	        "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
	    );
		String modifiedUrl = currentUrl.replace("&intl=false", "&intl=true");
		driver.navigate().to(modifiedUrl);
	}
}

