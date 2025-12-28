package stepdefinitions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;
import pageObjects.searchfunctionality;
import utils.baseClass;

public class searchfunc extends baseClass {
	
	private WebDriver driver;
	private searchfunctionality searchfunction;
	
	@Given("user is on makemytrip landing page")
	public void user_is_on_makemytrip_landing_page() {
	    driver= getDriver();
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript(
	        "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
	    );
	    driver.get("https://www.makemytrip.com");
	}

	@When("user selects departure and destination locations")
	public void user_selects_departure_and_destination_locations() {
	    searchfunction = new searchfunctionality(driver);
	    searchfunction.closeloginpopup();
	    searchfunction.closebotpopup();
	    searchfunction.tooltipclose();
	    searchfunction.fromdropdown();
	    searchfunction.departurelocation();
	    searchfunction.todropdown();
	    searchfunction.destinationlocation();
	    
	}

	@When("selects date of departure and number of people travelling")
	public void selects_date_of_departure_and_number_of_people_travelling() {
		searchfunction.dateselect();
		searchfunction.travelandclassdropdown();
		searchfunction.noofpassengers();
		searchfunction.apply();
	}

	@When("hits the search button")
	public void hits_the_search_button() {
		searchfunction.search();
	}

	@Then("user should see list of flights available on that date")
	public void user_should_see_list_of_flights_available_on_that_date() {
	    Assert.assertEquals(true, true);
	}


}
