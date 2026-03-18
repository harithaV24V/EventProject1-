package org.maven.project1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage  extends BaseClass{
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "c_ContactFirstName")
	private WebElement firstName;

	public WebElement getFirstName() {
		return firstName;
	}

	@FindBy(name = "c_ContactName")
	private WebElement LastName;

	public WebElement getLastName() {
		return LastName;
	}

	@FindBy(name = "ml_Email")
	private WebElement Email;

	public WebElement getEmail() {
		return Email;
	}

	@FindBy(name = "c_CompanyName")
	private WebElement company;

	public WebElement getCompany() {
		return company;
	}

	@FindBy(name = "ml_Password")
	private WebElement password;

	public WebElement getPassword() {
		return password;
	}

	@FindBy(xpath = "//div[@class=\"relative flex items-center shrink-0 h-6\"][1]")
	private WebElement checkbox;

	public WebElement getCheckbox() {
		return checkbox;
	}

	@FindBy(xpath = "(//button[@type='submit'])[4]")
	private WebElement submit;

	public WebElement getsubmit() {
		return submit;
	}

	
	
	
//	This is for login
	@FindBy(xpath = "//input[@id='username']")
	private WebElement Email1;

	public WebElement getEmail1() {
		return Email1;
	}

	@FindBy(id = "password")
	private WebElement Pass;

	public WebElement getPass() {
		return Pass;
	}

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginClick;

	public WebElement getLoginClick() {
		return loginClick;
	}

	@FindBy(xpath = "//div[contains(text(),'reCAPTCHA')]")
	private WebElement invalid;

	public WebElement getInvalidData() {
		return invalid;
	}

}
