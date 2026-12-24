package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilities.Elementutils;

public class Loginpage {


	private Elementutils utils;

	private By LoginLogo = By.xpath("//button[.//text()[normalize-space()='Admin']]");
	private By Username = By.xpath("//input[@placeholder=\"admin@corzaar.com\"]");
	private By Password = By.xpath("//input[@placeholder=\"Admin@123\"]");
	private By LoginBtn= By.xpath("//button[.//text()[normalize-space()='Authenticate Super-Admin']]");
	private By otppage=By.xpath("//p[contains(text(),'A two-factor authentication')]");
	private By errormsg =By.xpath("//p[text()=\"Login Failed\"]");
	private By otpfield=By.xpath("//input[@placeholder=\"123456\"]");
	private By loginAdminButton=By.xpath("//button[text()=\"Authorize Administrative Session\"]");

	public Loginpage( WebDriver driver) {
			this.utils= new Elementutils(driver);
	}
	public boolean isLoginpageDisplayed() {
		return utils.isDisplayed(LoginLogo);
	}

	public void EnterUsername(String username) {
		utils.sendKeys(Username, username);
	}
		public void EnterPassword(String password) {
			utils.sendKeys(Password, password);
		}
		public void ClickLogin() {
			utils.click(LoginBtn);
		}

		public boolean IsOtpPageDisplayed() {
			return utils.isDisplayed(otppage);
		}
	//	@FindBy(xpath = "//button[.//text()[normalize-space()='Merchant']]") public WebElement logo;
		public void ClickLogo() {
			utils.click(LoginLogo);
		}
		public boolean IsErrorDisplayed() {
			return utils.isDisplayed(errormsg);
		}
		public void validUn() {
			utils.sendKeys(Username,"kiaqtest@gmail.com");
			
		}
		public void validPw() {
			utils.sendKeys(Password,"Admin@123");
			
		}
		
	}

