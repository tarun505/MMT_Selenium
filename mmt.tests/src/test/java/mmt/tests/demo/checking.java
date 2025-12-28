package mmt.tests.demo;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class checking {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://www.makemytrip.com/");
		
		try {
			WebElement popup = driver.findElement(By.xpath("//span[@class='commonModal__close']"));
			if(popup.isDisplayed()) {
				popup.click();
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		try {
			WebElement botpopup = driver.findElement(By.xpath("//div[@class='tp-dt-header-icon'][position()=2]"));
			if(botpopup.isDisplayed()) {
				botpopup.click();
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		try {
			WebElement tooltip = driver.findElement(By.xpath("//div[@class='tooltipInfo']"));
			if(tooltip.isDisplayed()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
		        js.executeScript("document.elementFromPoint(500, 300).click();");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		driver.findElement(By.id("fromCity")).click();
		driver.findElement(By.xpath("//p[text()='Rajiv Gandhi International Airport']")).click();
		
		driver.findElement(By.id("toCity")).click();
		driver.findElement(By.xpath("//p[text()='Indira Gandhi International Airport']")).click();
		
	    WebElement date = driver.findElement(By.xpath("//div[@class='DayPicker-Day' and @aria-label='Tue Dec 30 2025']"));
	    date.click();
		driver.findElement(By.xpath("//span[text()='Travellers & Class']")).click();
		driver.findElement(By.xpath("(//ul[@class='guestCounter font12 darkText gbCounter']//li[3])[position()=1]")).click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(500, 350);"); 
		driver.findElement(By.xpath("//button[text()='APPLY']")).click();
		
		driver.findElement(By.xpath("//a[text()='Search']")).click();
		
	}

}
