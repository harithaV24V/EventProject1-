package org.maven.project1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseClass{
	static Actions a;

	public HomePage() {

		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath = "(//input[@type='text'])")
	private WebElement sendValues;

	public WebElement getSendValues() {
		return sendValues;
	}

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	private WebElement search;

	public WebElement getSearch() {
		return search;
	}

	@FindBy(xpath = "//a[text()='Login']")
	private WebElement login;

	public WebElement getlogin() {
		return login;
	}

	@FindBy(xpath = "//a[text()='Create your account now']")
	private WebElement newAccount;

	public WebElement getNewAccount() {
		return newAccount;
	}

	@FindBy(xpath = "//a[text()='Register as user']")
	private WebElement newUser;

	public WebElement getNewUser() {
		return newUser;
	}
//  Contrast change
	@FindBy(xpath="//a[@title=\"Accessibility: high contrast settings\"]")
	private WebElement ColorChange;
	public WebElement getChangeColor() {
		return ColorChange;
	}
	@FindBy(xpath="//span[contains(text(),'Switch to high contrast')]")
	private WebElement highContrast;
	public WebElement getContrast() {
		return highContrast;
	}
	@FindBy(xpath="(//button[@type='submit'])[4]")
	private WebElement update;
	public WebElement getUpdate() {
		return update;
	}
	@FindBy(id="language")
	private WebElement language;
	public WebElement getLanguage() {
		return language;
	}
	@FindBy(xpath="//a[text()='France']")
	private WebElement findLanguage;
	public WebElement getFindLanguage() {
		return findLanguage;
	}
}
