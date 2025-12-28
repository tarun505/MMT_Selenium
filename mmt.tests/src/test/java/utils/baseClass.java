package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class baseClass {
	
	private WebDriver driver;
	
	public WebDriver getDriver() {
		if(driver==null) {
			
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-extensions");
	        options.addArguments("--profile-directory=Default");
	        options.addArguments("--incognito");
	        options.addArguments("--disable-plugins-discovery");
	        options.addArguments("--start-maximized");
			driver = new ChromeDriver(options);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().deleteAllCookies();
			driver.manage().window().maximize();
			return driver;
		}
		return driver;
	}
}
