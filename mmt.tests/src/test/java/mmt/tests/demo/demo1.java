package mmt.tests.demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demo1 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/flight/search?itinerary=DEL-BLR-01/01/2026_BLR-DEL-06/01/2026&tripType=R&paxType=A-1_C-0_I-0&intl=true&cabinClass=E&lang=eng");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//p[text()=' Refundable Fares   ']")).click();
		
		Actions act = new Actions(driver);
		WebElement ele = driver.findElement(By.xpath("//div[@class='rangeslider__handle']"));
		act.clickAndHold();
		act.moveByOffset(0, 100);
		act.release();
		act.perform();
		
		driver.findElement(By.xpath("//p[text() = ' Air India   ']")).click();

	}

}
