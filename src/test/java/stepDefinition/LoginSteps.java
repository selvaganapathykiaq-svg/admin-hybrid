package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	WebDriver driver= driverFactory.getDriver();
Loginpage page=new Loginpage(driver);

	@Given("User is on login page")
	public void user_is_on_login_page() {
		page.ClickLogo();
	//    Assert.assertTrue(page.isLoginpageDisplayed(), "Loginpage is not displayed ");
	}
	@Given("User enters the {string} of user")
	public void user_enters_the_of_user(String string) {
	//page.ClickLogo();
	   page.EnterUsername(string);
	}
	@Given("User enters the {string} of password")
	public void user_enters_the_of_password(String string) {
	   page.EnterPassword(string);
	}
	@When("User clicks the sign-in button")
	public void user_clicks_the_sign_in_button() {
	  page.ClickLogin();
	}
	@Then("User will navigate to the dashboard with {string}")
	public void user_will_navigate_to_the_dashboard_with(String string) {
	   Assert.assertTrue(page.IsErrorDisplayed(), "User is not navigated to dashboard");
	}
	
	
	@When("user enter valid login details")
	public void user_enter_valid_login_details() {
	    // Write code here that turns the phrase above into concrete actions
		page.ClickLogo();
		 page.validUn();;
		 page.validPw();;
		 page.ClickLogin();
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("otp page should displayed")
	public void otp_page_should_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		 page.IsOtpPageDisplayed();
	   // throw new io.cucumber.java.PendingException();
	}

	/*
	@When("user enter valid {string} and {string}")
	public void user_enter_valid_and(String string, String string2) {
	    // Write code here that turns the phrase above into concrete actions
		page.ClickLogo();
		 page.validUn();;
		 page.validPw();;
		 page.ClickLogin();
		 
	   // throw new io.cucumber.java.PendingException();
	}
	@Then("otp page should open")
	public void otp_page_should_open(io.cucumber.datatable.DataTable dataTable) {
	   page.IsOtpPageDisplayed();
	    throw new io.cucumber.java.PendingException();
	}
	*/
	@When("user enter valid otp")
	public void user_enter_valid_otp() {
	    // Write code here that turns the phrase above into concrete actions
	 //   throw new io.cucumber.java.PendingException();
	}
	@When("User clicks login button")
	public void user_clicks_login_button() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
	}
	@Then("admin dashborad should  be display")
	public void admin_dashborad_should_be_display() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
	}

}
